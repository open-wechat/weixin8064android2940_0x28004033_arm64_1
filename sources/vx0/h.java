package vx0;

import com.tencent.mm.hardcoder.WXHardCoderJNI;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public int f387069a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f387070b;

    public void a(int i16) {
        int i17 = (~i16) & this.f387069a;
        this.f387069a = i17;
        if (i17 == 0) {
            WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcUpdateChatroomEnable(), this.f387070b);
            this.f387070b = 0;
        }
    }
}
