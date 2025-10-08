package tg;

import android.os.Parcel;
import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import oh5.f0;

/* loaded from: classes11.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Parcel f364309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlattParcelable f364310e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Parcel parcel, FlattParcelable flattParcelable) {
        super(0);
        this.f364309d = parcel;
        this.f364310e = flattParcelable;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        Parcel parcel = this.f364309d;
        FlattParcelable flattParcelable = this.f364310e;
        try {
            int i16 = parcel.readInt();
            if (i16 == FlattParcelable.access$figureVerForDecode(flattParcelable)) {
                com.tencent.matrix.battery.accumulate.persist.a.f33966a.j(flattParcelable, parcel);
                flattParcelable.setFromDecode(true);
            } else {
                flattParcelable.setVerMatch(false);
                m2.s("MicroMsg.proc.FlattParcelable", "ver mismatch, get=" + i16 + ", expected=" + FlattParcelable.access$figureVerForDecode(flattParcelable), null);
            }
            return f0.f319900a;
        } catch (Throwable th6) {
            throw new IOException("readFromParcel err: " + th6.getMessage());
        }
    }
}
