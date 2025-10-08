package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class p8 extends BaseAdapter {

    /* renamed from: d */
    public final List f61458d;

    /* renamed from: e */
    public final Context f61459e;

    /* renamed from: f */
    public final wu0.g f61460f;

    /* renamed from: g */
    public final /* synthetic */ SeeAccessVerifyInfoUI f61461g;

    public p8(SeeAccessVerifyInfoUI seeAccessVerifyInfoUI, Context context) {
        String[] strArrSplit;
        String[] strArrSplit2;
        this.f61461g = seeAccessVerifyInfoUI;
        ArrayList arrayList = new ArrayList();
        this.f61458d = arrayList;
        String[] strArrSplit3 = null;
        this.f61460f = null;
        this.f61459e = context;
        if (com.tencent.mm.sdk.platformtools.x8.K0(seeAccessVerifyInfoUI.f60973h)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeAccessVerifyInfoUI", "mInviteesUsernames null", null);
        } else {
            String[] strArrSplit4 = seeAccessVerifyInfoUI.f60973h.split(",");
            if (com.tencent.mm.sdk.platformtools.x8.K0(seeAccessVerifyInfoUI.f60972g)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeAccessVerifyInfoUI", "mInviteesNicknames null", null);
            } else {
                String[] strArrSplit5 = seeAccessVerifyInfoUI.f60972g.split(",");
                if (com.tencent.mm.sdk.platformtools.x8.K0(seeAccessVerifyInfoUI.f60975m)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeAccessVerifyInfoUI", "mInviteesAppids null", null);
                    strArrSplit = null;
                } else {
                    strArrSplit = seeAccessVerifyInfoUI.f60975m.split(",");
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(seeAccessVerifyInfoUI.f60974i)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeAccessVerifyInfoUI", "mInviteesDescids null", null);
                    strArrSplit2 = null;
                } else {
                    strArrSplit2 = seeAccessVerifyInfoUI.f60974i.split(",");
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(seeAccessVerifyInfoUI.f60976n)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeAccessVerifyInfoUI", "mInviteesHeadimgurls null", null);
                } else {
                    strArrSplit3 = seeAccessVerifyInfoUI.f60976n.split(",");
                }
                arrayList.clear();
                int i16 = 0;
                while (i16 < strArrSplit4.length) {
                    SeeAccessVerifyInfoUI seeAccessVerifyInfoUI2 = this.f61461g;
                    String str = strArrSplit4[i16];
                    String str2 = (strArrSplit5.length <= i16 || com.tencent.mm.sdk.platformtools.x8.K0(strArrSplit5[i16])) ? strArrSplit4[i16] : strArrSplit5[i16];
                    String str3 = "";
                    String str4 = (strArrSplit == null || strArrSplit.length <= i16 || com.tencent.mm.sdk.platformtools.x8.K0(strArrSplit[i16])) ? "" : strArrSplit[i16];
                    String str5 = (strArrSplit2 == null || strArrSplit2.length <= i16 || com.tencent.mm.sdk.platformtools.x8.K0(strArrSplit2[i16])) ? "" : strArrSplit2[i16];
                    if (strArrSplit3 != null && strArrSplit3.length > i16 && !com.tencent.mm.sdk.platformtools.x8.K0(strArrSplit3[i16])) {
                        str3 = strArrSplit3[i16];
                    }
                    arrayList.add(new n8(seeAccessVerifyInfoUI2, str, str2, str4, str5, str3));
                    i16++;
                }
            }
        }
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417294o = R.raw.default_avatar;
        this.f61460f = fVar.a();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f61458d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return ((ArrayList) this.f61458d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        q8 q8VarL6;
        Context context = this.f61459e;
        SeeAccessVerifyInfoUI seeAccessVerifyInfoUI = this.f61461g;
        if (view == null) {
            view = View.inflate(context, R.layout.chc, null);
            q8VarL6 = seeAccessVerifyInfoUI.L6(view);
        } else {
            q8VarL6 = (q8) view.getTag();
            if (q8VarL6 == null) {
                q8VarL6 = seeAccessVerifyInfoUI.L6(view);
            }
        }
        q8VarL6.f61487a.setVisibility(0);
        q8VarL6.f61488b.setVisibility(0);
        vu0.a aVarB = vu0.a.b();
        ArrayList arrayList = (ArrayList) this.f61458d;
        aVarB.h(((n8) arrayList.get(i16)).f61417e, q8VarL6.f61487a, this.f61460f);
        TextView textView = q8VarL6.f61488b;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str = ((n8) arrayList.get(i16)).f61414b;
        if (str == null) {
            str = "";
        }
        float textSize = q8VarL6.f61488b.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        if (com.tencent.mm.storage.d3.d4(((n8) arrayList.get(i16)).f61413a)) {
            seeAccessVerifyInfoUI.G = true;
            gl.p8 p8Var = new gl.p8();
            String str2 = ((n8) arrayList.get(i16)).f61416d;
            if (str2 == null) {
                str2 = "";
            }
            p8Var.field_appid = str2;
            String str3 = ((n8) arrayList.get(i16)).f61415c;
            p8Var.field_wordingId = str3 != null ? str3 : "";
            p8Var.field_language = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
            ((wx0.l) ((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).da()).x0(p8Var, new String[]{"appid", "wordingId", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE});
            if (TextUtils.isEmpty(p8Var.field_wording)) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(p8Var.field_appid) && !com.tencent.mm.sdk.platformtools.x8.K0(p8Var.field_wordingId)) {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(p8Var.field_wordingId);
                    if (!com.tencent.mm.sdk.platformtools.x8.C0(q8VarL6.f61489c.getTag(), "first")) {
                        seeAccessVerifyInfoUI.H = true;
                        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
                        o60.b0 b0Var = (o60.b0) bv4.n0.c(o60.b0.class);
                        String str4 = p8Var.field_appid;
                        String str5 = p8Var.field_language;
                        ((n60.k) b0Var).getClass();
                        s1Var.g(new ox0.z(str4, str5, linkedList, 0));
                    }
                }
                q8VarL6.f61489c.setVisibility(4);
                q8VarL6.f61489c.setTag("first");
            } else {
                q8VarL6.f61489c.setVisibility(0);
                q8VarL6.f61489c.setText("\uff20" + p8Var.field_wording);
            }
        } else {
            q8VarL6.f61489c.setVisibility(8);
        }
        view.setOnClickListener(new o8(this, i16));
        return view;
    }
}
