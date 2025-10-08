package gm5;

import com.tencent.mars.cdn.CdnLogic;
import java.lang.reflect.Array;

/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean[] f254584a = new boolean[256];

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f254585b = new byte[256];

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f254586c = new byte[18002];

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f254587d = new byte[18002];

    /* renamed from: e, reason: collision with root package name */
    public final int[] f254588e = new int[256];

    /* renamed from: f, reason: collision with root package name */
    public final int[][] f254589f;

    /* renamed from: g, reason: collision with root package name */
    public final int[][] f254590g;

    /* renamed from: h, reason: collision with root package name */
    public final int[][] f254591h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f254592i;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f254593j;

    /* renamed from: k, reason: collision with root package name */
    public final char[] f254594k;

    /* renamed from: l, reason: collision with root package name */
    public final char[][] f254595l;

    /* renamed from: m, reason: collision with root package name */
    public final byte[] f254596m;

    /* renamed from: n, reason: collision with root package name */
    public int[] f254597n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f254598o;

    public a(int i16) {
        int[] iArr = {6, CdnLogic.kAppTypeFestivalVideo};
        Class cls = Integer.TYPE;
        this.f254589f = (int[][]) Array.newInstance((Class<?>) cls, iArr);
        this.f254590g = (int[][]) Array.newInstance((Class<?>) cls, 6, CdnLogic.kAppTypeFestivalVideo);
        this.f254591h = (int[][]) Array.newInstance((Class<?>) cls, 6, CdnLogic.kAppTypeFestivalVideo);
        this.f254592i = new int[6];
        this.f254593j = new int[CdnLogic.kAppTypeFestivalImage];
        this.f254594k = new char[256];
        this.f254595l = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, CdnLogic.kAppTypeFestivalVideo);
        this.f254596m = new byte[6];
        this.f254598o = new byte[i16 * 100000];
    }
}
