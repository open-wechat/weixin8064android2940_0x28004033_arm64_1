package com.tencent.pigeon.flutter_voip;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/MinimizeParams;", "", "showAlertIfNoPermission", "", "needPop", "needAnimation", "(ZZZ)V", "getNeedAnimation", "()Z", "getNeedPop", "getShowAlertIfNoPermission", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class MinimizeParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean needAnimation;
    private final boolean needPop;
    private final boolean showAlertIfNoPermission;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/MinimizeParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip/MinimizeParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MinimizeParams fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            return new MinimizeParams(zBooleanValue, zBooleanValue2, ((Boolean) obj3).booleanValue());
        }
    }

    public MinimizeParams(boolean z16, boolean z17, boolean z18) {
        this.showAlertIfNoPermission = z16;
        this.needPop = z17;
        this.needAnimation = z18;
    }

    public static /* synthetic */ MinimizeParams copy$default(MinimizeParams minimizeParams, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = minimizeParams.showAlertIfNoPermission;
        }
        if ((i16 & 2) != 0) {
            z17 = minimizeParams.needPop;
        }
        if ((i16 & 4) != 0) {
            z18 = minimizeParams.needAnimation;
        }
        return minimizeParams.copy(z16, z17, z18);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getShowAlertIfNoPermission() {
        return this.showAlertIfNoPermission;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getNeedPop() {
        return this.needPop;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getNeedAnimation() {
        return this.needAnimation;
    }

    public final MinimizeParams copy(boolean showAlertIfNoPermission, boolean needPop, boolean needAnimation) {
        return new MinimizeParams(showAlertIfNoPermission, needPop, needAnimation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MinimizeParams)) {
            return false;
        }
        MinimizeParams minimizeParams = (MinimizeParams) other;
        return this.showAlertIfNoPermission == minimizeParams.showAlertIfNoPermission && this.needPop == minimizeParams.needPop && this.needAnimation == minimizeParams.needAnimation;
    }

    public final boolean getNeedAnimation() {
        return this.needAnimation;
    }

    public final boolean getNeedPop() {
        return this.needPop;
    }

    public final boolean getShowAlertIfNoPermission() {
        return this.showAlertIfNoPermission;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.showAlertIfNoPermission) * 31) + Boolean.hashCode(this.needPop)) * 31) + Boolean.hashCode(this.needAnimation);
    }

    public final List<Object> toList() {
        return c0.i(Boolean.valueOf(this.showAlertIfNoPermission), Boolean.valueOf(this.needPop), Boolean.valueOf(this.needAnimation));
    }

    public String toString() {
        return "MinimizeParams(showAlertIfNoPermission=" + this.showAlertIfNoPermission + ", needPop=" + this.needPop + ", needAnimation=" + this.needAnimation + ')';
    }
}
