package vj;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ia {

    /* renamed from: d, reason: collision with root package name */
    public static final ia f383104d;

    /* renamed from: e, reason: collision with root package name */
    public static final ia f383105e;

    /* renamed from: f, reason: collision with root package name */
    public static final ia f383106f;

    /* renamed from: g, reason: collision with root package name */
    public static final ia f383107g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ia[] f383108h;

    static {
        ia iaVar = new ia(LiteAppCenter.FRAMEWORK_TYPE_NONE, 0, 0);
        f383104d = iaVar;
        ia iaVar2 = new ia(StateEvent.ProcessResult.SUCCEED, 1, 1);
        f383105e = iaVar2;
        ia iaVar3 = new ia("fail", 2, 2);
        f383106f = iaVar3;
        ia iaVar4 = new ia("cancel", 3, 3);
        f383107g = iaVar4;
        ia[] iaVarArr = {iaVar, iaVar2, iaVar3, iaVar4};
        f383108h = iaVarArr;
        wh5.b.a(iaVarArr);
    }

    public ia(String str, int i16, int i17) {
    }

    public static ia valueOf(String str) {
        return (ia) Enum.valueOf(ia.class, str);
    }

    public static ia[] values() {
        return (ia[]) f383108h.clone();
    }
}
