package jd4;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f279363a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f279364b;

    /* renamed from: c, reason: collision with root package name */
    public Size f279365c;

    /* renamed from: d, reason: collision with root package name */
    public int f279366d;

    public a(int i16) {
        this.f279363a = i16;
        String[] strArr = new String[2];
        for (int i17 = 0; i17 < 2; i17++) {
            strArr[i17] = "";
        }
        this.f279364b = strArr;
    }

    public int hashCode() {
        boolean z16 = x8.f182599a;
        return (int) System.currentTimeMillis();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("apiLevel ");
        sb6.append(this.f279366d);
        sb6.append(",cameraid: ");
        sb6.append(this.f279363a);
        sb6.append(" and preview size is");
        Size size = this.f279365c;
        sb6.append(size != null ? Integer.valueOf(size.getWidth()) : null);
        sb6.append('*');
        Size size2 = this.f279365c;
        sb6.append(size2 != null ? Integer.valueOf(size2.getHeight()) : null);
        return sb6.toString();
    }
}
