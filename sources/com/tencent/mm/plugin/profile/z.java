package com.tencent.mm.plugin.profile;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import java.util.LinkedList;
import nt0.n8;
import nt0.w6;
import nt0.x7;
import nt0.y7;
import nt0.z7;

/* loaded from: classes7.dex */
public class z implements bw.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d3 f145526a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f145527b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f145528c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f145529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f145530e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f145531f;

    public z(l lVar, d3 d3Var, int i16, String str, LinkedList linkedList, String str2) {
        this.f145531f = lVar;
        this.f145526a = d3Var;
        this.f145527b = i16;
        this.f145528c = str;
        this.f145529d = linkedList;
        this.f145530e = str2;
    }

    @Override // bw.i1
    public void onResult(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            l lVar = this.f145531f;
            final xp4.a aVar = new xp4.a(lVar.f144801d, new a0(this));
            String str = this.f145528c;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            final d3 d3Var = this.f145526a;
            if (zIsEmpty) {
                str = d3Var.f248426y1;
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(str);
            final LinkedList linkedList = this.f145529d;
            if (!zIsEmpty2) {
                aVar.m(str);
                aVar.b(d3Var.h1(), linkedList, false, "");
                return;
            }
            ((w6) x7.a()).d(d3Var.h1());
            ((LinkedList) lVar.f144814t).add(d3Var.h1());
            z7 z7VarA = x7.a();
            String strH1 = d3Var.h1();
            final String str2 = this.f145530e;
            ((w6) z7VarA).a(strH1, str2, new y7() { // from class: com.tencent.mm.plugin.profile.z$$a
                @Override // nt0.y7
                public final void a(String str3, boolean z16) {
                    String str4;
                    h7 h7VarR = n8.b().r();
                    d3 d3Var2 = d3Var;
                    d3 d3VarN = ((o3) h7VarR).n(d3Var2.h1(), true);
                    if (d3VarN == null || (str4 = d3VarN.f248426y1) == null) {
                        str4 = "";
                    }
                    if (TextUtils.isEmpty(str4)) {
                        m2.e("MicroMsg.NewContactWidgetNormal", "[-] chatbot: getContact during addContact still get empty antispam ticket.", null);
                    }
                    xp4.a aVar2 = aVar;
                    aVar2.m(str4);
                    aVar2.a(d3Var2.h1(), str2, linkedList);
                }
            });
        }
    }
}
