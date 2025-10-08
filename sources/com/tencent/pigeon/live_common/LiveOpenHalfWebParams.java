package com.tencent.pigeon.live_common;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 22\u00020\u0001:\u00012B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001bJ\u000b\u0010 \u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010#\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010&\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010'\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u0086\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00c6\u0001\u00a2\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000100J\t\u00101\u001a\u00020\fH\u00d6\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0006\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0007\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001e\u0010\u0014\u00a8\u00063"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveOpenHalfWebParams;", "", "halfScreenHeight", "", "enableFullScreenGesture", "", "isMenuShown", "isRefreshIconShown", "enableMaskBlur", "navTranslucent", "enableDragToClose", "navColor", "", "halfScreenBackgroundColor", "arrowBgMode", "Lcom/tencent/pigeon/live_common/LiveOpenHalfWebParamsArrowBgMode;", "(Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/pigeon/live_common/LiveOpenHalfWebParamsArrowBgMode;)V", "getArrowBgMode", "()Lcom/tencent/pigeon/live_common/LiveOpenHalfWebParamsArrowBgMode;", "getEnableDragToClose", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnableFullScreenGesture", "getEnableMaskBlur", "getHalfScreenBackgroundColor", "()Ljava/lang/String;", "getHalfScreenHeight", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNavColor", "getNavTranslucent", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/pigeon/live_common/LiveOpenHalfWebParamsArrowBgMode;)Lcom/tencent/pigeon/live_common/LiveOpenHalfWebParams;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class LiveOpenHalfWebParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LiveOpenHalfWebParamsArrowBgMode arrowBgMode;
    private final Boolean enableDragToClose;
    private final Boolean enableFullScreenGesture;
    private final Boolean enableMaskBlur;
    private final String halfScreenBackgroundColor;
    private final Long halfScreenHeight;
    private final Boolean isMenuShown;
    private final Boolean isRefreshIconShown;
    private final String navColor;
    private final Boolean navTranslucent;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveOpenHalfWebParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_common/LiveOpenHalfWebParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveOpenHalfWebParams fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Boolean bool = (Boolean) list.get(1);
            Boolean bool2 = (Boolean) list.get(2);
            Boolean bool3 = (Boolean) list.get(3);
            Boolean bool4 = (Boolean) list.get(4);
            Boolean bool5 = (Boolean) list.get(5);
            Boolean bool6 = (Boolean) list.get(6);
            String str = (String) list.get(7);
            String str2 = (String) list.get(8);
            Integer num = (Integer) list.get(9);
            return new LiveOpenHalfWebParams(lValueOf, bool, bool2, bool3, bool4, bool5, bool6, str, str2, num != null ? LiveOpenHalfWebParamsArrowBgMode.INSTANCE.ofRaw(num.intValue()) : null);
        }
    }

    public LiveOpenHalfWebParams() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getHalfScreenHeight() {
        return this.halfScreenHeight;
    }

    /* renamed from: component10, reason: from getter */
    public final LiveOpenHalfWebParamsArrowBgMode getArrowBgMode() {
        return this.arrowBgMode;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getEnableFullScreenGesture() {
        return this.enableFullScreenGesture;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getIsMenuShown() {
        return this.isMenuShown;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getIsRefreshIconShown() {
        return this.isRefreshIconShown;
    }

    /* renamed from: component5, reason: from getter */
    public final Boolean getEnableMaskBlur() {
        return this.enableMaskBlur;
    }

    /* renamed from: component6, reason: from getter */
    public final Boolean getNavTranslucent() {
        return this.navTranslucent;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getEnableDragToClose() {
        return this.enableDragToClose;
    }

    /* renamed from: component8, reason: from getter */
    public final String getNavColor() {
        return this.navColor;
    }

    /* renamed from: component9, reason: from getter */
    public final String getHalfScreenBackgroundColor() {
        return this.halfScreenBackgroundColor;
    }

    public final LiveOpenHalfWebParams copy(Long halfScreenHeight, Boolean enableFullScreenGesture, Boolean isMenuShown, Boolean isRefreshIconShown, Boolean enableMaskBlur, Boolean navTranslucent, Boolean enableDragToClose, String navColor, String halfScreenBackgroundColor, LiveOpenHalfWebParamsArrowBgMode arrowBgMode) {
        return new LiveOpenHalfWebParams(halfScreenHeight, enableFullScreenGesture, isMenuShown, isRefreshIconShown, enableMaskBlur, navTranslucent, enableDragToClose, navColor, halfScreenBackgroundColor, arrowBgMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveOpenHalfWebParams)) {
            return false;
        }
        LiveOpenHalfWebParams liveOpenHalfWebParams = (LiveOpenHalfWebParams) other;
        return o.b(this.halfScreenHeight, liveOpenHalfWebParams.halfScreenHeight) && o.b(this.enableFullScreenGesture, liveOpenHalfWebParams.enableFullScreenGesture) && o.b(this.isMenuShown, liveOpenHalfWebParams.isMenuShown) && o.b(this.isRefreshIconShown, liveOpenHalfWebParams.isRefreshIconShown) && o.b(this.enableMaskBlur, liveOpenHalfWebParams.enableMaskBlur) && o.b(this.navTranslucent, liveOpenHalfWebParams.navTranslucent) && o.b(this.enableDragToClose, liveOpenHalfWebParams.enableDragToClose) && o.b(this.navColor, liveOpenHalfWebParams.navColor) && o.b(this.halfScreenBackgroundColor, liveOpenHalfWebParams.halfScreenBackgroundColor) && this.arrowBgMode == liveOpenHalfWebParams.arrowBgMode;
    }

    public final LiveOpenHalfWebParamsArrowBgMode getArrowBgMode() {
        return this.arrowBgMode;
    }

    public final Boolean getEnableDragToClose() {
        return this.enableDragToClose;
    }

    public final Boolean getEnableFullScreenGesture() {
        return this.enableFullScreenGesture;
    }

    public final Boolean getEnableMaskBlur() {
        return this.enableMaskBlur;
    }

    public final String getHalfScreenBackgroundColor() {
        return this.halfScreenBackgroundColor;
    }

    public final Long getHalfScreenHeight() {
        return this.halfScreenHeight;
    }

    public final String getNavColor() {
        return this.navColor;
    }

    public final Boolean getNavTranslucent() {
        return this.navTranslucent;
    }

    public int hashCode() {
        Long l16 = this.halfScreenHeight;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Boolean bool = this.enableFullScreenGesture;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isMenuShown;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isRefreshIconShown;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.enableMaskBlur;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.navTranslucent;
        int iHashCode6 = (iHashCode5 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.enableDragToClose;
        int iHashCode7 = (iHashCode6 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str = this.navColor;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.halfScreenBackgroundColor;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LiveOpenHalfWebParamsArrowBgMode liveOpenHalfWebParamsArrowBgMode = this.arrowBgMode;
        return iHashCode9 + (liveOpenHalfWebParamsArrowBgMode != null ? liveOpenHalfWebParamsArrowBgMode.hashCode() : 0);
    }

    public final Boolean isMenuShown() {
        return this.isMenuShown;
    }

    public final Boolean isRefreshIconShown() {
        return this.isRefreshIconShown;
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[10];
        objArr[0] = this.halfScreenHeight;
        objArr[1] = this.enableFullScreenGesture;
        objArr[2] = this.isMenuShown;
        objArr[3] = this.isRefreshIconShown;
        objArr[4] = this.enableMaskBlur;
        objArr[5] = this.navTranslucent;
        objArr[6] = this.enableDragToClose;
        objArr[7] = this.navColor;
        objArr[8] = this.halfScreenBackgroundColor;
        LiveOpenHalfWebParamsArrowBgMode liveOpenHalfWebParamsArrowBgMode = this.arrowBgMode;
        objArr[9] = liveOpenHalfWebParamsArrowBgMode != null ? Integer.valueOf(liveOpenHalfWebParamsArrowBgMode.getRaw()) : null;
        return c0.i(objArr);
    }

    public String toString() {
        return "LiveOpenHalfWebParams(halfScreenHeight=" + this.halfScreenHeight + ", enableFullScreenGesture=" + this.enableFullScreenGesture + ", isMenuShown=" + this.isMenuShown + ", isRefreshIconShown=" + this.isRefreshIconShown + ", enableMaskBlur=" + this.enableMaskBlur + ", navTranslucent=" + this.navTranslucent + ", enableDragToClose=" + this.enableDragToClose + ", navColor=" + this.navColor + ", halfScreenBackgroundColor=" + this.halfScreenBackgroundColor + ", arrowBgMode=" + this.arrowBgMode + ')';
    }

    public LiveOpenHalfWebParams(Long l16, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str, String str2, LiveOpenHalfWebParamsArrowBgMode liveOpenHalfWebParamsArrowBgMode) {
        this.halfScreenHeight = l16;
        this.enableFullScreenGesture = bool;
        this.isMenuShown = bool2;
        this.isRefreshIconShown = bool3;
        this.enableMaskBlur = bool4;
        this.navTranslucent = bool5;
        this.enableDragToClose = bool6;
        this.navColor = str;
        this.halfScreenBackgroundColor = str2;
        this.arrowBgMode = liveOpenHalfWebParamsArrowBgMode;
    }

    public /* synthetic */ LiveOpenHalfWebParams(Long l16, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str, String str2, LiveOpenHalfWebParamsArrowBgMode liveOpenHalfWebParamsArrowBgMode, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : bool, (i16 & 4) != 0 ? null : bool2, (i16 & 8) != 0 ? null : bool3, (i16 & 16) != 0 ? null : bool4, (i16 & 32) != 0 ? null : bool5, (i16 & 64) != 0 ? null : bool6, (i16 & 128) != 0 ? null : str, (i16 & 256) != 0 ? null : str2, (i16 & 512) == 0 ? liveOpenHalfWebParamsArrowBgMode : null);
    }
}
