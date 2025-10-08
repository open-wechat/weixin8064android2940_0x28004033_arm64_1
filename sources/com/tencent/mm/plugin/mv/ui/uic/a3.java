package com.tencent.mm.plugin.mv.ui.uic;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import wq4.lh4;
import wq4.mg4;

/* loaded from: classes4.dex */
public final class a3 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f142209d;

    public a3(c3 c3Var) {
        this.f142209d = c3Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        lh4 lh4Var;
        LinkedList linkedList;
        LinkedList linkedList2;
        zt0.a aVar = (zt0.a) obj;
        if (aVar.f9202a == au0.f.f9194e) {
            StringBuilder sb6 = new StringBuilder("syncBeatTrack sceneEnd errType:");
            sb6.append(aVar.f9203b);
            sb6.append(" errCode:");
            int i16 = aVar.f9204c;
            sb6.append(i16);
            sb6.append(" errMsg:");
            sb6.append(aVar.f9205d);
            sb6.append(" flexSize:");
            mg4 mg4Var = (mg4) aVar.f9207f;
            sb6.append((mg4Var == null || (linkedList2 = mg4Var.f404890e) == null) ? null : new Integer(linkedList2.size()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerDataUIC", sb6.toString(), null);
            if (i16 == 0 && (lh4Var = (lh4) this.f142209d.f142261f.getValue()) != null) {
                lh4Var.set(6, Integer.valueOf((mg4Var == null || (linkedList = mg4Var.f404890e) == null) ? 20 : linkedList.size()));
            }
        }
        return oh5.f0.f319900a;
    }
}
