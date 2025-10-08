package com.tencent.mm.voipmp.support.history;

import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.VoIP_ilink_msg_detailStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import nt0.w1;
import org.json.JSONArray;
import org.json.JSONException;
import r53.i3;
import rg0.j1;

/* loaded from: classes3.dex */
public final class g extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f200415d;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerAdapter f200416e;

    /* renamed from: f, reason: collision with root package name */
    public Long f200417f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f200415d = new ArrayList();
    }

    public final void B3(int i16, a voipTalkerConvertData) {
        o.g(voipTalkerConvertData, "voipTalkerConvertData");
        Long l16 = this.f200417f;
        if (l16 != null) {
            o.d(l16);
            long jLongValue = l16.longValue();
            String talkername = ((b) voipTalkerConvertData).f200411d;
            o.g(talkername, "talkername");
            VoIP_ilink_msg_detailStruct voIP_ilink_msg_detailStruct = new VoIP_ilink_msg_detailStruct();
            long j16 = 2;
            voIP_ilink_msg_detailStruct.f58758d = 2L;
            if (o.b(w1.s(), talkername)) {
                j16 = 1;
            } else {
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(talkername, true);
                if (!(d3VarN != null && d3VarN.u2())) {
                    j16 = 3;
                }
            }
            voIP_ilink_msg_detailStruct.f58760f = j16;
            voIP_ilink_msg_detailStruct.f58759e = jLongValue;
            voIP_ilink_msg_detailStruct.k();
        }
        Intent intent = new Intent();
        AppCompatActivity activity = getActivity();
        int i17 = ContactInfoUI.U;
        intent.setClass(activity, ContactInfoUI.class);
        intent.putExtra("Contact_User", ((b) voipTalkerConvertData).f200411d);
        AppCompatActivity activity2 = getActivity();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/voipmp/support/history/VoIPHistoryData", "onClickTalker", "(ILcom/tencent/mm/voipmp/support/history/IVoIPHistoryConvertData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity2, "com/tencent/mm/voipmp/support/history/VoIPHistoryData", "onClickTalker", "(ILcom/tencent/mm/voipmp/support/history/IVoIPHistoryConvertData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        byte[] bArrDecode = Base64.decode(getIntent().getStringExtra("userInfos"), 0);
        o.f(bArrDecode, "decode(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        o.f(UTF_8, "UTF_8");
        try {
            ys4.c.d(new JSONArray(new String(bArrDecode, UTF_8)), new f(this));
            Long l16 = this.f200417f;
            if (l16 != null) {
                o.d(l16);
                long jLongValue = l16.longValue();
                VoIP_ilink_msg_detailStruct voIP_ilink_msg_detailStruct = new VoIP_ilink_msg_detailStruct();
                voIP_ilink_msg_detailStruct.f58758d = 1L;
                voIP_ilink_msg_detailStruct.f58759e = jLongValue;
                voIP_ilink_msg_detailStruct.k();
            }
        } catch (JSONException e16) {
            throw new RuntimeException(e16);
        }
    }
}
