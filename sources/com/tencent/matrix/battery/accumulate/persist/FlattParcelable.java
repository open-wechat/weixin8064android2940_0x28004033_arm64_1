package com.tencent.matrix.battery.accumulate.persist;

import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import ph5.c1;
import ph5.n0;
import rd5.t0;
import tg.b;
import tg.l;
import tg.n;
import tg.p;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b&\u0018\u0000 ,2\u00020\u0001:\u0001-J#\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\bH\u0004J0\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0004J\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0004J4\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0004J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\u0013\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001f\u001a\u00020\u0017H\u0016R\"\u0010 \u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010&\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R\"\u0010)\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%\u00a8\u0006."}, d2 = {"Lcom/tencent/matrix/battery/accumulate/persist/FlattParcelable;", "Landroid/os/Parcelable;", "R", "Lkotlin/Function0;", "block", "lock", "(Ldi5/a;)Ljava/lang/Object;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "asMutable", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "", "field", "safe", "Landroid/os/Parcel;", "parcel", "Loh5/f0;", "readFromParcel", "clear", "dest", "", "flags", "writeToParcel", "describeContents", "", "other", "", "equals", "hashCode", "fromDecode", "Z", "getFromDecode", "()Z", "setFromDecode", "(Z)V", "verMatch", "getVerMatch", "setVerMatch", "canEdit", "getCanEdit", "setCanEdit", "Companion", "tg/l", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public abstract class FlattParcelable implements Parcelable {
    public static final l Companion = new l(null);
    private static final String TAG = "MicroMsg.proc.FlattParcelable";
    private boolean canEdit;
    private boolean fromDecode;
    private boolean verMatch = true;

    public static final int access$figureVerForDecode(FlattParcelable flattParcelable) {
        flattParcelable.getClass();
        a aVar = a.f33966a;
        return flattParcelable.getCurrVer() + 16000;
    }

    public final <T> List<T> asMutable(List<? extends T> list) {
        o.g(list, "<this>");
        return m0.b(list);
    }

    public void clear() {
        n nVar = new n(this);
        if (o.b(Looper.myLooper(), Looper.getMainLooper())) {
            ((t0) t0.f344539d).g(nVar);
        } else {
            nVar.run();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!o.b(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        a aVar = a.f33966a;
        o.e(other, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.persist.FlattParcelable");
        FlattParcelable flattParcelable = (FlattParcelable) other;
        List<Field> listF = aVar.f(getClass());
        if (listF.size() == getSize()) {
            listF.size();
            flattParcelable.getSize();
        }
        if (listF.isEmpty()) {
            return true;
        }
        for (Field field : listF) {
            if (!o.b(field.get(this), field.get(flattParcelable))) {
                return false;
            }
        }
        return true;
    }

    public final boolean getCanEdit() {
        return this.canEdit;
    }

    public abstract int getCurrVer();

    public final boolean getFromDecode() {
        return this.fromDecode;
    }

    public abstract int getSize();

    public final boolean getVerMatch() {
        return this.verMatch;
    }

    public int hashCode() {
        return super.hashCode() + 1919 + 810;
    }

    public <R> R lock(di5.a block) {
        R r16;
        o.g(block, "block");
        synchronized (this) {
            this.canEdit = true;
            r16 = (R) block.invoke();
            this.canEdit = false;
        }
        return r16;
    }

    public void readFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        lock(new tg.o(parcel, this));
    }

    public final <T> List<T> safe(List<? extends T> field) {
        o.g(field, "field");
        boolean z16 = !this.canEdit;
        if (b.a()) {
            m2.j(TAG, "visitList: readOnly=" + z16, null);
        }
        return z16 ? n0.Q0(field) : asMutable(field);
    }

    public final void setCanEdit(boolean z16) {
        this.canEdit = z16;
    }

    public final void setFromDecode(boolean z16) {
        this.fromDecode = z16;
    }

    public final void setVerMatch(boolean z16) {
        this.verMatch = z16;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        lock(new p(dest, this, i16));
    }

    public final <K, V> Map<K, V> asMutable(Map<K, ? extends V> map) {
        o.g(map, "<this>");
        return m0.c(map);
    }

    public final <K, V> Map<K, V> safe(Map<K, ? extends V> field) {
        o.g(field, "field");
        boolean z16 = !this.canEdit;
        if (b.a()) {
            m2.j(TAG, "visitMap: readOnly=" + z16, null);
        }
        return z16 ? c1.q(field) : asMutable(field);
    }
}
