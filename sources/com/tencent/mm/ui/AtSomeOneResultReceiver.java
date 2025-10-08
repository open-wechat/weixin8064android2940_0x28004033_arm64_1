package com.tencent.mm.ui;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.os.ResultReceiver;
import android.widget.EditText;
import com.tencent.mm.R;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/ui/AtSomeOneResultReceiver;", "Landroid/support/v4/os/ResultReceiver;", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class AtSomeOneResultReceiver extends ResultReceiver {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtSomeOneResultReceiver(Handler handler) {
        super(handler);
        kotlin.jvm.internal.o.g(handler, "handler");
    }

    @Override // android.support.v4.os.ResultReceiver
    public void a(int i16, Bundle bundle) {
        int length;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AtSomeOneResultReceiver", "onReceiveResult resultCode:%s, resultData:%s", Integer.valueOf(i16), bundle);
        if (!k1.f195852f) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AtSomeOneResultReceiver", "not first return from AT!!", null);
            return;
        }
        if (i16 != -1 || bundle == null) {
            return;
        }
        int i17 = 0;
        k1.f195852f = false;
        String string = bundle.getString("KSelectUserList");
        String string2 = bundle.getString("chatroomName");
        String[] strArr = string != null ? (String[]) wk5.n0.b0(string, new String[]{","}, false, 0, 6, null).toArray(new String[0]) : null;
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(string2);
        LinkedList<String> linkedList = new LinkedList();
        if (string2 != null && string != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AtSomeOneResultReceiver", "update at someone record on receive result from transmit", null);
            ((c90.d) ((d90.s0) bv4.n0.c(d90.s0.class))).aa(string2, string);
        }
        kotlin.jvm.internal.o.d(strArr);
        for (String str : strArr) {
            String string3 = kotlin.jvm.internal.o.b(str, "notify@all") ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.a6j, "") : nt0.b2.r(e2VarG0, str, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AtSomeOneResultReceiver", "atSomeOne username:%s", str);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string3)) {
                kotlin.jvm.internal.o.d(string3);
                linkedList.add(string3);
                LinkedHashMap linkedHashMap = k1.f195850d;
                if (linkedHashMap != null) {
                    linkedHashMap.put(string3, str);
                }
            }
        }
        EditText editText = k1.f195847a;
        if (editText == null) {
            return;
        }
        String string4 = editText.getText().toString();
        String strSubstring = string4.substring(0, k1.f195849c);
        int i18 = k1.f195849c;
        for (String str2 : linkedList) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                if (i17 > 0) {
                    strSubstring = strSubstring + "@" + str2 + '\u2005';
                    length = str2.length() + 2;
                } else {
                    strSubstring = strSubstring + str2 + '\u2005';
                    length = str2.length() + 1;
                }
                i18 += length;
            }
            i17++;
        }
        String str3 = strSubstring + string4.substring(k1.f195849c, string4.length());
        EditText editText2 = k1.f195847a;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        float textSize = k1.f195847a.getTextSize();
        ((w90.e) xVar).getClass();
        editText2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str3, textSize));
        if (i18 < 0 || i18 > k1.f195847a.getText().length()) {
            EditText editText3 = k1.f195847a;
            editText3.setSelection(editText3.getText().length());
        } else {
            k1.f195847a.setSelection(i18);
        }
        k1.f195847a.setFocusable(true);
        k1.f195847a.setFocusableInTouchMode(true);
        k1.f195847a.requestFocus();
    }
}
