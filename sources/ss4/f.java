package ss4;

import gp3.j;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public class f extends j {

    /* renamed from: d */
    public final int f358801d;

    public f() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "pid", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "status", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "totalCount", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "tickCount", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "tickRate", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "networkTickCount", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "networkTickRate", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "fromTimestamp", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "fromTimestampFormat", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "fromCurrentProcessMin", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fromLastProcessMin", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fromLastDeepBackgroundMin", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fromLastForegroundMin", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fromLastScreenMin", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fromLastNetworkMin", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fromLastTickMin", "", 2, false, null)});
        this.f358801d = iAppendAttrs;
        super.set__serialName("ProcessStatus");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0, 0, 0, fValueOf, 0, fValueOf, -1L, "", -1, -1, -1, -1, -1, -1, -1});
    }

    public float A() {
        return super.getFloat(this.f358801d + 4);
    }

    public int B() {
        return super.getInteger(this.f358801d + 2);
    }

    public void C(int i16) {
        super.set(this.f358801d + 9, Integer.valueOf(i16));
    }

    public void D(int i16) {
        super.set(this.f358801d + 11, Integer.valueOf(i16));
    }

    public void E(int i16) {
        super.set(this.f358801d + 12, Integer.valueOf(i16));
    }

    public void G(int i16) {
        super.set(this.f358801d + 14, Integer.valueOf(i16));
    }

    public void H(int i16) {
        super.set(this.f358801d + 10, Integer.valueOf(i16));
    }

    public void J(int i16) {
        super.set(this.f358801d + 13, Integer.valueOf(i16));
    }

    public void K(int i16) {
        super.set(this.f358801d + 15, Integer.valueOf(i16));
    }

    public void L(long j16) {
        super.set(this.f358801d + 7, Long.valueOf(j16));
    }

    public void M(String str) {
        super.set(this.f358801d + 8, str);
    }

    public void O(int i16) {
        super.set(this.f358801d + 5, Integer.valueOf(i16));
    }

    public void P(float f16) {
        super.set(this.f358801d + 6, Float.valueOf(f16));
    }

    public void Q(int i16) {
        super.set(this.f358801d + 0, Integer.valueOf(i16));
    }

    public void R(int i16) {
        super.set(this.f358801d + 1, Integer.valueOf(i16));
    }

    public void S(int i16) {
        super.set(this.f358801d + 3, Integer.valueOf(i16));
    }

    public void U(float f16) {
        super.set(this.f358801d + 4, Float.valueOf(f16));
    }

    public void W(int i16) {
        super.set(this.f358801d + 2, Integer.valueOf(i16));
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        o.g(fieldSerializeName, "fieldSerializeName");
        return false;
    }

    public int k() {
        return super.getInteger(this.f358801d + 9);
    }

    public int m() {
        return super.getInteger(this.f358801d + 11);
    }

    public int o() {
        return super.getInteger(this.f358801d + 12);
    }

    public int p() {
        return super.getInteger(this.f358801d + 14);
    }

    public int r() {
        return super.getInteger(this.f358801d + 10);
    }

    public int s() {
        return super.getInteger(this.f358801d + 13);
    }

    public int t() {
        return super.getInteger(this.f358801d + 15);
    }

    public long u() {
        return super.getLong(this.f358801d + 7);
    }

    public int w() {
        return super.getInteger(this.f358801d + 5);
    }

    public float x() {
        return super.getFloat(this.f358801d + 6);
    }

    public int y() {
        return super.getInteger(this.f358801d + 1);
    }

    public int z() {
        return super.getInteger(this.f358801d + 3);
    }
}
