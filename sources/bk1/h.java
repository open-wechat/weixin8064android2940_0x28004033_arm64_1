package bk1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.LinkedList;
import java.util.List;
import s00.x0;
import wq4.cj;
import wq4.jp1;

/* loaded from: classes12.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f16620a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final y3 f16621b;

    static {
        oh5.h.a(g.f16619d);
        r4 r4VarG = com.tencent.mm.pluginsdk.model.z.f179182a.g();
        kotlin.jvm.internal.o.f(r4VarG, "<get-mmkv>(...)");
        f16621b = new y3(r4VarG, 15552000L);
    }

    public static void a(h hVar, Context context, String str, String str2, int i16, List list, jp1 jp1Var, String str3, byte[] bArr, di5.l lVar, int i17, Object obj) {
        List<cj> list2 = (i17 & 16) != 0 ? null : list;
        jp1 jp1Var2 = (i17 & 32) != 0 ? null : jp1Var;
        String str4 = (i17 & 64) != 0 ? null : str3;
        byte[] bArr2 = (i17 & 128) != 0 ? null : bArr;
        hVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (str == null || str2 == null) {
            return;
        }
        m2.j("MicroMsg.BrandEcsFinderLiveUtil", "enterFinderLive, bizUserName=" + str + ", exportId=" + str2 + ", scene=" + i16 + ", sessionBuffer=" + str4, null);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        if (!(list2 == null || list2.isEmpty())) {
            for (cj cjVar : list2) {
                linkedList.add(cjVar.f396448e);
                linkedList2.add(cjVar.f396447d);
            }
        }
        ((v4) ((x0) n0.c(x0.class))).lb(context, str2, str, Integer.valueOf(i16), linkedList, linkedList2, jp1Var2, str4, bArr2);
    }
}
