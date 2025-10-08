package rq0;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes3.dex */
public final class r5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f348305d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(RecordConfigProvider recordConfigProvider) {
        super(0);
        this.f348305d = recordConfigProvider;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f348305d.M.getInt("KEY_POST_ENTERSCENE", 0);
        return Boolean.valueOf(60 == i16 || 61 == i16);
    }
}
