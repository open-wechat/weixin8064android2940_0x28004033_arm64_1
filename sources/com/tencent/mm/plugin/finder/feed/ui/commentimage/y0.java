package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.autogen.events.FinderCommentChangeEvent;
import com.tencent.mm.plugin.finder.storage.kd0;
import dl.va;

/* loaded from: classes2.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f104156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f104157e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f104158f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(b1 b1Var, sf2.y0 y0Var, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f104156d = b1Var;
        this.f104157e = y0Var;
        this.f104158f = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            long id6 = this.f104156d.B3().getId();
            long itemId = this.f104157e.getItemId();
            boolean z16 = !this.f104158f.f292771d;
            FinderCommentChangeEvent finderCommentChangeEvent = new FinderCommentChangeEvent();
            va vaVar = finderCommentChangeEvent.f51611g;
            vaVar.f214343a = id6;
            vaVar.f214344b = itemId;
            vaVar.f214345c = z16 ? kd0.X : kd0.Y;
            finderCommentChangeEvent.e();
        }
        return oh5.f0.f319900a;
    }
}
