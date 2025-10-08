package jg;

import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f279777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f279778e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, String str) {
        super(1);
        this.f279777d = fVar;
        this.f279778e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        final byte[] data = (byte[]) obj;
        o.g(data, "data");
        final MagicBrush magicBrush = this.f279777d.f279780b;
        magicBrush.getClass();
        final String str = this.f279778e;
        magicBrush.n(new Runnable() { // from class: fg.i$$b
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                byte[] bArr = data;
                MBRuntime mBRuntime = magicBrush;
                mBRuntime.nativeNotifyLoadDataFromURL(mBRuntime.f30017a, str2, bArr);
            }
        });
        return f0.f319900a;
    }
}
