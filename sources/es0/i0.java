package es0;

import com.tencent.maas.model.MJMusicInfo;
import j1.d5;

/* loaded from: classes6.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f223405d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(d5 d5Var) {
        super(1);
        this.f223405d = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String musicID = ((MJMusicInfo) z0.h(this.f223405d).get(((Number) obj).intValue())).getMusicID();
        kotlin.jvm.internal.o.f(musicID, "getMusicID(...)");
        return musicID;
    }
}
