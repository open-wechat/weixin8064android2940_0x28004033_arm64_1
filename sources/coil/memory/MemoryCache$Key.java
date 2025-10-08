package coil.memory;

import android.os.Parcel;
import android.os.Parcelable;
import coil.size.Size;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"coil/memory/MemoryCache$Key", "Landroid/os/Parcelable;", "Complex", "Simple", "Lcoil/memory/MemoryCache$Key$Simple;", "Lcoil/memory/MemoryCache$Key$Complex;", "coil-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes8.dex */
public abstract class MemoryCache$Key implements Parcelable {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcoil/memory/MemoryCache$Key$Complex;", "Lcoil/memory/MemoryCache$Key;", "coil-base_release"}, k = 1, mv = {1, 5, 1})
    public static final /* data */ class Complex extends MemoryCache$Key {
        public static final Parcelable.Creator<Complex> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        public final String f25604d;

        /* renamed from: e, reason: collision with root package name */
        public final List f25605e;

        /* renamed from: f, reason: collision with root package name */
        public final Size f25606f;

        /* renamed from: g, reason: collision with root package name */
        public final Map f25607g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complex(String base, List transformations, Size size, Map parameters) {
            super(null);
            o.g(base, "base");
            o.g(transformations, "transformations");
            o.g(parameters, "parameters");
            this.f25604d = base;
            this.f25605e = transformations;
            this.f25606f = size;
            this.f25607g = parameters;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Complex)) {
                return false;
            }
            Complex complex = (Complex) obj;
            return o.b(this.f25604d, complex.f25604d) && o.b(this.f25605e, complex.f25605e) && o.b(this.f25606f, complex.f25606f) && o.b(this.f25607g, complex.f25607g);
        }

        public int hashCode() {
            int iHashCode = ((this.f25604d.hashCode() * 31) + this.f25605e.hashCode()) * 31;
            Size size = this.f25606f;
            return ((iHashCode + (size == null ? 0 : size.hashCode())) * 31) + this.f25607g.hashCode();
        }

        public String toString() {
            return "Complex(base=" + this.f25604d + ", transformations=" + this.f25605e + ", size=" + this.f25606f + ", parameters=" + this.f25607g + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i16) {
            o.g(out, "out");
            out.writeString(this.f25604d);
            out.writeStringList(this.f25605e);
            out.writeParcelable(this.f25606f, i16);
            Map map = this.f25607g;
            out.writeInt(map.size());
            for (Map.Entry entry : map.entrySet()) {
                out.writeString((String) entry.getKey());
                out.writeString((String) entry.getValue());
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcoil/memory/MemoryCache$Key$Simple;", "Lcoil/memory/MemoryCache$Key;", "coil-base_release"}, k = 1, mv = {1, 5, 1})
    public static final /* data */ class Simple extends MemoryCache$Key {
        public static final Parcelable.Creator<Simple> CREATOR = new b();

        /* renamed from: d, reason: collision with root package name */
        public final String f25608d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Simple(String value) {
            super(null);
            o.g(value, "value");
            this.f25608d = value;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Simple) && o.b(this.f25608d, ((Simple) obj).f25608d);
        }

        public int hashCode() {
            return this.f25608d.hashCode();
        }

        public String toString() {
            return "Simple(value=" + this.f25608d + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i16) {
            o.g(out, "out");
            out.writeString(this.f25608d);
        }
    }

    public MemoryCache$Key(i iVar) {
    }
}
