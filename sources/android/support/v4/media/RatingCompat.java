package android.support.v4.media;

import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new r();

    /* renamed from: d */
    public final int f4773d;

    /* renamed from: e */
    public final float f4774e;

    /* renamed from: f */
    public Object f4775f;

    public RatingCompat(int i16, float f16) {
        this.f4773d = i16;
        this.f4774e = f16;
    }

    public static RatingCompat a(Object obj) {
        RatingCompat ratingCompat;
        float f16;
        RatingCompat ratingCompat2 = null;
        if (obj != null) {
            Rating rating = (Rating) obj;
            int iB = s.b(rating);
            if (!s.e(rating)) {
                switch (iB) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        ratingCompat2 = new RatingCompat(iB, -1.0f);
                        break;
                }
            } else {
                switch (iB) {
                    case 1:
                        ratingCompat = new RatingCompat(1, s.d(rating) ? 1.0f : 0.0f);
                        ratingCompat2 = ratingCompat;
                        break;
                    case 2:
                        ratingCompat = new RatingCompat(2, s.f(rating) ? 1.0f : 0.0f);
                        ratingCompat2 = ratingCompat;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        float fC = s.c(rating);
                        if (iB == 3) {
                            f16 = 3.0f;
                        } else if (iB == 4) {
                            f16 = 4.0f;
                        } else if (iB == 5) {
                            f16 = 5.0f;
                        }
                        if (fC >= 0.0f && fC <= f16) {
                            ratingCompat2 = new RatingCompat(iB, fC);
                            break;
                        }
                        break;
                    case 6:
                        float fA = s.a(rating);
                        if (fA >= 0.0f && fA <= 100.0f) {
                            ratingCompat2 = new RatingCompat(6, fA);
                            break;
                        }
                        break;
                    default:
                        return null;
                }
            }
            ratingCompat2.f4775f = obj;
        }
        return ratingCompat2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f4773d;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Rating:style=");
        sb6.append(this.f4773d);
        sb6.append(" rating=");
        float f16 = this.f4774e;
        sb6.append(f16 < 0.0f ? "unrated" : String.valueOf(f16));
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f4773d);
        parcel.writeFloat(this.f4774e);
    }
}
