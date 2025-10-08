package com.tencent.mm.plugin.finder.feed.model;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.hd;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f102010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCommentInfo f102011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f102012f;

    public g0(m0 m0Var, FinderCommentInfo finderCommentInfo, long j16) {
        this.f102010d = m0Var;
        this.f102011e = finderCommentInfo;
        this.f102012f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0 m0Var = this.f102010d;
        String str = m0Var.f102290h;
        StringBuilder sb6 = new StringBuilder("show desc comment, content=");
        FinderCommentInfo finderCommentInfo = this.f102011e;
        sb6.append(finderCommentInfo.getContent());
        sb6.append(", feedId=");
        long j16 = this.f102012f;
        sb6.append(ah0.v.t(j16));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        AppCompatActivity activity = m0Var.f102289g;
        kotlin.jvm.internal.o.g(activity, "activity");
        hd hdVar = (hd) d05.z.f207384a.a(activity).e(hd.class);
        if (hdVar != null) {
            androidx.lifecycle.j0 j0VarP3 = hdVar.P3(j16);
            LinkedList linkedList = new LinkedList();
            linkedList.add(finderCommentInfo);
            j0VarP3.postValue(linkedList);
        }
    }
}
