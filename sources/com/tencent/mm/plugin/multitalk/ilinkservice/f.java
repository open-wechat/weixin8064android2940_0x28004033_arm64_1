package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.mm.modeltalkroom.VideoGroupMember;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f140770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f140771e;

    public f(c cVar, List list) {
        this.f140771e = cVar;
        this.f140770d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f140771e;
        if (cVar.f140713a != null) {
            List<VideoGroupMember> list = this.f140770d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "onVideoGroupMemberChange:%s", list);
            com.tencent.mm.plugin.multitalk.model.v0 v0Var = cVar.f140713a;
            if (v0Var.x()) {
                v0Var.f141364q.clear();
                com.tencent.mm.plugin.multitalk.model.a2 a2VarN = v0Var.n();
                boolean z16 = false;
                for (VideoGroupMember videoGroupMember : list) {
                    int i16 = videoGroupMember.f67497g;
                    if (i16 == 2 || i16 == 3) {
                        v0Var.f141364q.add(videoGroupMember.f67495e);
                    }
                    if (a2VarN != null && videoGroupMember.f67498h == 101) {
                        a2VarN.j(videoGroupMember.f67495e);
                        v0Var.f141364q.add(videoGroupMember.f67495e);
                        z16 = true;
                    }
                }
                r83.g gVar = r83.g.f343355a;
                r83.g.f343367m = Math.max(r83.g.f343367m, v0Var.f141364q.size());
                if (v0Var.L == null) {
                    v0Var.L = new com.tencent.mm.plugin.multitalk.model.k2();
                }
                com.tencent.mm.plugin.multitalk.model.k2 k2Var = v0Var.L;
                if (k2Var != null) {
                    ArrayList arrayList = new ArrayList();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkScreenCastManager", "memberList is " + list, null);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (!kotlin.jvm.internal.o.b(((VideoGroupMember) obj).f67495e, nt0.w1.s())) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        VideoGroupMember videoGroupMember2 = (VideoGroupMember) it.next();
                        di5.l lVar = (di5.l) k2Var.f141229d.get(Integer.valueOf(videoGroupMember2.f67498h));
                        if (lVar != null) {
                            String wxUserName = videoGroupMember2.f67495e;
                            kotlin.jvm.internal.o.f(wxUserName, "wxUserName");
                            lVar.invoke(wxUserName);
                        }
                        int i17 = videoGroupMember2.f67498h;
                        if (i17 == 101 || i17 == 102) {
                            arrayList.add(videoGroupMember2.f67495e);
                        }
                    }
                    k2Var.f141228c = arrayList;
                    r83.g gVar2 = r83.g.f343355a;
                    r83.g.f343369o = Math.max(r83.g.f343369o, arrayList.size());
                }
                ArrayList arrayList3 = (ArrayList) v0Var.f141366r;
                arrayList3.clear();
                arrayList3.addAll(list);
                if (a2VarN != null && !z16) {
                    a2VarN.k();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onVideoGroupMemberChange %s", v0Var.f141364q);
                com.tencent.mm.plugin.multitalk.model.z zVar = v0Var.C;
                if (zVar != null) {
                    zVar.k4();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MT.MultiTalkManager", "uiCallback is NULL !!!", null);
                }
            }
        }
    }
}
