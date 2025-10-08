package tg;

import android.os.Parcel;
import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import java.io.IOException;
import oh5.f0;

/* loaded from: classes11.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Parcel f364311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlattParcelable f364312e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f364313f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Parcel parcel, FlattParcelable flattParcelable, int i16) {
        super(0);
        this.f364311d = parcel;
        this.f364312e = flattParcelable;
        this.f364313f = i16;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        FlattParcelable flattParcelable = this.f364312e;
        Parcel parcel = this.f364311d;
        try {
            parcel.writeInt(FlattParcelable.access$figureVerForDecode(flattParcelable));
            com.tencent.matrix.battery.accumulate.persist.a.f33966a.k(flattParcelable, parcel, this.f364313f);
            return f0.f319900a;
        } catch (Throwable th6) {
            throw new IOException("writeToParcel err: " + th6.getMessage());
        }
    }
}
