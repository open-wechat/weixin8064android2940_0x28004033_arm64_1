package ko1;

import io.flutter.embedding.android.KeyboardMap;
import java.util.Set;

/* loaded from: classes10.dex */
public abstract class h2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Integer[][] f292031a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean[] f292032b;

    /* renamed from: c, reason: collision with root package name */
    public static final Set f292033c;

    static {
        Integer[][] numArr = {new Integer[]{0, 20, 2, 3, 16}, new Integer[]{4}, new Integer[]{5}, new Integer[]{6}, new Integer[]{7}, new Integer[]{8}, new Integer[]{9}, new Integer[]{15}, new Integer[]{18}, new Integer[]{17}, new Integer[]{10, 11}, new Integer[]{19}};
        f292031a = numArr;
        boolean[] zArr = new boolean[numArr.length];
        zArr[3] = true;
        f292032b = zArr;
        f292033c = ph5.z.y0(new String[]{"wxaFlattenFileSystem", "wxaNonFlattenFileSystem", "WxaJsCodeCache", "WxaSnapshotJsCodeCache", "WxaWASMCache", "appBrandXnetModelCache", "WxaCodePkgsCache", "WxaCodePkgsCacheGlobal", "AppBrandWxAudioCache", "WxaShaderCache"});
    }

    public static final long a(com.tencent.mm.plugin.appbrand.appstorage.l0 l0Var) {
        return (l0Var.f71854a.hashCode() & KeyboardMap.kValueMask) | ((KeyboardMap.kValueMask & ((l0Var.f71856c.hashCode() ^ l0Var.f71855b.hashCode()) & Integer.MAX_VALUE)) << 32);
    }
}
