package com.tencent.mm.accessibility.base;

import com.tencent.mm.accessibility.core.AccConstants;
import com.tencent.mm.accessibility.type.IdType;
import com.tencent.mm.accessibility.type.ViewType;
import com.tencent.mm.accessibility.uitl.IdUtil;
import di5.l;
import gl.d4;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u00105\u001a\u000204\u0012\b\b\u0001\u00107\u001a\u00020\u0006\u0012\b\b\u0001\u0010;\u001a\u00020\u0006\u00a2\u0006\u0004\bc\u0010dJ\u000f\u0010\u0005\u001a\u00020\u0002H\u0010\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u001a\u0010\b\u001a\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eJ\u0019\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00002\b\b\u0001\u0010\u0014\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0017\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0006J\u0010\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\fJ\u0006\u0010\u001b\u001a\u00020\u0000J\u001a\u0010\u001b\u001a\u00020\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\nJ\u001a\u0010\u001e\u001a\u00020\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\nJ$\u0010\u001e\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\nJ&\u0010#\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006J\u0006\u0010$\u001a\u00020\u0000J\b\u0010%\u001a\u00020\u0000H\u0007J\u0006\u0010&\u001a\u00020\u0000J\u0010\u0010(\u001a\u00020\u00002\b\b\u0001\u0010'\u001a\u00020\u0006J$\u0010(\u001a\u00020\u00002\b\b\u0001\u0010'\u001a\u00020\u00062\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\nJ\u001a\u0010+\u001a\u00020\u00002\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\nJ.\u0010+\u001a\u00020\u00002\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\n2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\nJ\u001a\u0010.\u001a\u00020\u00002\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020,0\nJ\u001a\u00100\u001a\u00020\u00002\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\nJ\u001a\u00102\u001a\u00020\u00002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\nJ\b\u00103\u001a\u00020\u0002H\u0002R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b5\u00106R\u001a\u00107\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001a\u0010;\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\f\n\u0004\b;\u00108\u001a\u0004\b<\u0010:R$\u0010=\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010C\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR.\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\n8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR0\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\bN\u0010I\u001a\u0004\bO\u0010K\"\u0004\bP\u0010MR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010%\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0[8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b]\u0010^R0\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b/\u0010I\u001a\u0004\b_\u0010K\"\u0004\b`\u0010MR0\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b1\u0010I\u001a\u0004\ba\u0010K\"\u0004\bb\u0010M\u00a8\u0006e"}, d2 = {"Lcom/tencent/mm/accessibility/base/ViewSetter;", "Lcom/tencent/mm/accessibility/base/Confirmable;", "Loh5/f0;", "confirm$plugin_autoaccessibility_release", "()V", "confirm", "", d4.COL_ID, "desc", "descFormat", "Lkotlin/Function1;", "Landroid/view/View;", "", "callback", "Lcom/tencent/mm/accessibility/type/ViewType;", "type", "idRes", "setContentDescByAnotherView$plugin_autoaccessibility_release", "(I)Lcom/tencent/mm/accessibility/base/ViewSetter;", "setContentDescByAnotherView", "stringRes", "setContentDesc$plugin_autoaccessibility_release", "setContentDesc", "valueByView", "valueByString", "key", "valueByKey", "disable", "", "function", "talkOn", "left", "top", "right", "bottom", "expand", "disExpand", "disableChild", "disableChildren", "targetId", "clickAs", "condition", "check", "checkOn", "Lxc3/q;", "getSecurityCheckView", "setSecurityCheck", "forwardCallback", "onSeekForward", "backwardCallback", "onSeekBackward", "checkValue", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "ownerConfig", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "rootId", "I", "getRootId$plugin_autoaccessibility_release", "()I", "viewId", "getViewId$plugin_autoaccessibility_release", "contentRes", "Ljava/lang/Integer;", "getContentRes$plugin_autoaccessibility_release", "()Ljava/lang/Integer;", "setContentRes$plugin_autoaccessibility_release", "(Ljava/lang/Integer;)V", "contentResType", "Ljava/lang/String;", "getContentResType$plugin_autoaccessibility_release", "()Ljava/lang/String;", "setContentResType$plugin_autoaccessibility_release", "(Ljava/lang/String;)V", "Ldi5/l;", "getDisable$plugin_autoaccessibility_release", "()Ldi5/l;", "setDisable$plugin_autoaccessibility_release", "(Ldi5/l;)V", "descCallback", "getDescCallback$plugin_autoaccessibility_release", "setDescCallback$plugin_autoaccessibility_release", "Lcom/tencent/mm/accessibility/type/ViewType;", "getType$plugin_autoaccessibility_release", "()Lcom/tencent/mm/accessibility/type/ViewType;", "setType$plugin_autoaccessibility_release", "(Lcom/tencent/mm/accessibility/type/ViewType;)V", "Z", "getDisableChild$plugin_autoaccessibility_release", "()Z", "setDisableChild$plugin_autoaccessibility_release", "(Z)V", "", "", "placeHolderValueList", "Ljava/util/List;", "getForwardCallback$plugin_autoaccessibility_release", "setForwardCallback$plugin_autoaccessibility_release", "getBackwardCallback$plugin_autoaccessibility_release", "setBackwardCallback$plugin_autoaccessibility_release", "<init>", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;II)V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ViewSetter extends Confirmable {
    public static final int $stable = 8;
    private l backwardCallback;
    private Integer contentRes;
    private String contentResType;
    private l descCallback;
    private l disable;
    private boolean disableChild;
    private l forwardCallback;
    private final MMBaseAccessibilityConfig ownerConfig;
    private final List<Object> placeHolderValueList;
    private final int rootId;
    private ViewType type;
    private final int viewId;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IdType.values().length];
            try {
                iArr[IdType.Id.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewSetter(MMBaseAccessibilityConfig ownerConfig, int i16, int i17) {
        super(ownerConfig);
        o.g(ownerConfig, "ownerConfig");
        this.ownerConfig = ownerConfig;
        this.rootId = i16;
        this.viewId = i17;
        this.disable = AccConstants.ConditionConstants.INSTANCE.getDEFAULT_DISABLE_FALSE();
        this.placeHolderValueList = new ArrayList();
    }

    private final void checkValue() {
        if (this.contentRes == null) {
            throw new IllegalArgumentException("check layoutId,id must not be null and must set contentDesc res");
        }
    }

    public final ViewSetter checkOn(l check) {
        o.g(check, "check");
        checkOn(check, ViewSetter$checkOn$1$1.INSTANCE);
        return this;
    }

    public final ViewSetter clickAs(int targetId) {
        clickAs(targetId, ViewSetter$clickAs$1$1.INSTANCE);
        return this;
    }

    @Override // com.tencent.mm.accessibility.base.Confirmable
    public void confirm$plugin_autoaccessibility_release() {
        if (this.contentRes != null && this.contentResType != null) {
            ArrayList arrayList = new ArrayList();
            String str = this.contentResType;
            o.d(str);
            arrayList.add(str);
            Integer num = this.contentRes;
            o.d(num);
            arrayList.add(num);
            arrayList.addAll(this.placeHolderValueList);
            MapExpandKt.putData(this.ownerConfig.getViewRootDescMap$plugin_autoaccessibility_release(), this.viewId, this.rootId, arrayList);
        }
        l lVar = this.disable;
        AccConstants.ConditionConstants conditionConstants = AccConstants.ConditionConstants.INSTANCE;
        if (o.b(lVar, conditionConstants.getDEFAULT_DISABLE_TRUE())) {
            List<Integer> list = this.ownerConfig.getDisFocusViewRootMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.viewId));
            if (list != null) {
                list.add(Integer.valueOf(this.rootId));
            } else {
                Map<Integer, List<Integer>> disFocusViewRootMap$plugin_autoaccessibility_release = this.ownerConfig.getDisFocusViewRootMap$plugin_autoaccessibility_release();
                Integer numValueOf = Integer.valueOf(this.viewId);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(this.rootId));
                disFocusViewRootMap$plugin_autoaccessibility_release.put(numValueOf, arrayList2);
            }
        } else if (!o.b(this.disable, conditionConstants.getDEFAULT_DISABLE_FALSE())) {
            MapExpandKt.putData(this.ownerConfig.getDisFocusConditionViewRootMap$plugin_autoaccessibility_release(), this.viewId, this.rootId, this.disable);
        }
        l lVar2 = this.descCallback;
        if (lVar2 != null) {
            this.ownerConfig.addCallback$plugin_autoaccessibility_release(this.rootId, this.viewId, lVar2);
        }
        ViewType viewType = this.type;
        if (viewType != null) {
            MapExpandKt.putData(this.ownerConfig.getTypeMap$plugin_autoaccessibility_release(), this.viewId, this.rootId, viewType);
        }
        if (this.disableChild) {
            List<Integer> list2 = this.ownerConfig.getDisableChildViewRootMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.viewId));
            if (list2 != null) {
                list2.add(Integer.valueOf(this.rootId));
            } else {
                Map<Integer, List<Integer>> disableChildViewRootMap$plugin_autoaccessibility_release = this.ownerConfig.getDisableChildViewRootMap$plugin_autoaccessibility_release();
                Integer numValueOf2 = Integer.valueOf(this.viewId);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(this.rootId));
                disableChildViewRootMap$plugin_autoaccessibility_release.put(numValueOf2, arrayList3);
            }
        }
        MapExpandKt.putData(this.ownerConfig.getViewRootSeekCallback$plugin_autoaccessibility_release(), this.viewId, this.rootId, new oh5.l(this.forwardCallback, this.backwardCallback));
    }

    public final ViewSetter desc(int i16) {
        int i17 = WhenMappings.$EnumSwitchMapping$0[IdUtil.INSTANCE.getType(i16).ordinal()];
        if (i17 == 1) {
            setContentDescByAnotherView$plugin_autoaccessibility_release(i16);
        } else if (i17 == 2) {
            setContentDesc$plugin_autoaccessibility_release(i16);
        }
        return this;
    }

    public final ViewSetter descFormat(int i16) {
        setContentDesc$plugin_autoaccessibility_release(i16);
        return this;
    }

    public final ViewSetter disExpand() {
        Map<Integer, List<Integer>> viewRootDisableExpandList$plugin_autoaccessibility_release = this.ownerConfig.getViewRootDisableExpandList$plugin_autoaccessibility_release();
        Integer numValueOf = Integer.valueOf(this.viewId);
        List<Integer> arrayList = viewRootDisableExpandList$plugin_autoaccessibility_release.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            viewRootDisableExpandList$plugin_autoaccessibility_release.put(numValueOf, arrayList);
        }
        arrayList.add(Integer.valueOf(this.rootId));
        return this;
    }

    public final ViewSetter disable() {
        this.disable = AccConstants.ConditionConstants.INSTANCE.getDEFAULT_DISABLE_TRUE();
        return this;
    }

    public final ViewSetter disableChild() {
        this.disableChild = true;
        return this;
    }

    public final ViewSetter disableChildren() {
        this.disableChild = true;
        return this;
    }

    public final ViewSetter expand(int left, int top, int right, int bottom) {
        MapExpandKt.putData(this.ownerConfig.getViewRootAreaMap$plugin_autoaccessibility_release(), this.viewId, this.rootId, new int[]{Math.max(left, 0), Math.max(top, 0), Math.max(right, 0), Math.max(bottom, 0)});
        return this;
    }

    /* renamed from: getBackwardCallback$plugin_autoaccessibility_release, reason: from getter */
    public final l getBackwardCallback() {
        return this.backwardCallback;
    }

    /* renamed from: getContentRes$plugin_autoaccessibility_release, reason: from getter */
    public final Integer getContentRes() {
        return this.contentRes;
    }

    /* renamed from: getContentResType$plugin_autoaccessibility_release, reason: from getter */
    public final String getContentResType() {
        return this.contentResType;
    }

    /* renamed from: getDescCallback$plugin_autoaccessibility_release, reason: from getter */
    public final l getDescCallback() {
        return this.descCallback;
    }

    /* renamed from: getDisable$plugin_autoaccessibility_release, reason: from getter */
    public final l getDisable() {
        return this.disable;
    }

    /* renamed from: getDisableChild$plugin_autoaccessibility_release, reason: from getter */
    public final boolean getDisableChild() {
        return this.disableChild;
    }

    /* renamed from: getForwardCallback$plugin_autoaccessibility_release, reason: from getter */
    public final l getForwardCallback() {
        return this.forwardCallback;
    }

    /* renamed from: getRootId$plugin_autoaccessibility_release, reason: from getter */
    public final int getRootId() {
        return this.rootId;
    }

    /* renamed from: getType$plugin_autoaccessibility_release, reason: from getter */
    public final ViewType getType() {
        return this.type;
    }

    /* renamed from: getViewId$plugin_autoaccessibility_release, reason: from getter */
    public final int getViewId() {
        return this.viewId;
    }

    public final ViewSetter onSeekBackward(l backwardCallback) {
        o.g(backwardCallback, "backwardCallback");
        this.backwardCallback = backwardCallback;
        return this;
    }

    public final ViewSetter onSeekForward(l forwardCallback) {
        o.g(forwardCallback, "forwardCallback");
        this.forwardCallback = forwardCallback;
        return this;
    }

    public final void setBackwardCallback$plugin_autoaccessibility_release(l lVar) {
        this.backwardCallback = lVar;
    }

    public final ViewSetter setContentDesc$plugin_autoaccessibility_release(int stringRes) {
        this.contentResType = "string_resource_type";
        this.contentRes = Integer.valueOf(stringRes);
        return this;
    }

    public final ViewSetter setContentDescByAnotherView$plugin_autoaccessibility_release(int idRes) {
        this.contentResType = "id_resource_type";
        this.contentRes = Integer.valueOf(idRes);
        return this;
    }

    public final void setContentRes$plugin_autoaccessibility_release(Integer num) {
        this.contentRes = num;
    }

    public final void setContentResType$plugin_autoaccessibility_release(String str) {
        this.contentResType = str;
    }

    public final void setDescCallback$plugin_autoaccessibility_release(l lVar) {
        this.descCallback = lVar;
    }

    public final void setDisable$plugin_autoaccessibility_release(l lVar) {
        o.g(lVar, "<set-?>");
        this.disable = lVar;
    }

    public final void setDisableChild$plugin_autoaccessibility_release(boolean z16) {
        this.disableChild = z16;
    }

    public final void setForwardCallback$plugin_autoaccessibility_release(l lVar) {
        this.forwardCallback = lVar;
    }

    public final ViewSetter setSecurityCheck(l getSecurityCheckView) {
        o.g(getSecurityCheckView, "getSecurityCheckView");
        MapExpandKt.putData(this.ownerConfig.getSecurityCheckViewMap$plugin_autoaccessibility_release(), this.viewId, this.rootId, getSecurityCheckView);
        return this;
    }

    public final void setType$plugin_autoaccessibility_release(ViewType viewType) {
        this.type = viewType;
    }

    public final ViewSetter talkOn(l function) {
        o.g(function, "function");
        MapExpandKt.putData(this.ownerConfig.getTalkMap$plugin_autoaccessibility_release(), this.viewId, this.rootId, function);
        return this;
    }

    public final ViewSetter type(ViewType type) {
        o.g(type, "type");
        this.type = type;
        return this;
    }

    public final ViewSetter valueByKey(String key) {
        o.g(key, "key");
        this.placeHolderValueList.add("param_method_type");
        this.placeHolderValueList.add(key);
        String str = this.ownerConfig.getParamMap$plugin_autoaccessibility_release().get(key);
        if (str == null || str.length() == 0) {
            this.ownerConfig.getParamMap$plugin_autoaccessibility_release().put(key, "");
        }
        return this;
    }

    public final ViewSetter valueByString(int stringRes) {
        this.placeHolderValueList.add("string_resource_type");
        this.placeHolderValueList.add(Integer.valueOf(stringRes));
        return this;
    }

    public final ViewSetter valueByView(int idRes) {
        this.placeHolderValueList.add("id_resource_type");
        this.placeHolderValueList.add(Integer.valueOf(idRes));
        return this;
    }

    public final ViewSetter checkOn(l check, l condition) {
        o.g(check, "check");
        o.g(condition, "condition");
        MapExpandKt.putData(this.ownerConfig.getViewRootCheckedMap$plugin_autoaccessibility_release(), this.viewId, this.rootId, new oh5.l(check, condition));
        return this;
    }

    public final ViewSetter clickAs(int i16, l condition) {
        o.g(condition, "condition");
        MapExpandKt.putData(this.ownerConfig.getClickViewRootTargetMap$plugin_autoaccessibility_release(), this.viewId, this.rootId, new oh5.l(Integer.valueOf(i16), condition));
        return this;
    }

    public final ViewSetter disable(l disable) {
        o.g(disable, "disable");
        this.disable = disable;
        return this;
    }

    public final ViewSetter talkOn(int i16, l function) {
        o.g(function, "function");
        MapExpandKt.putData(this.ownerConfig.getTalkMap$plugin_autoaccessibility_release(), this.viewId, this.rootId, function);
        MapExpandKt.putData(this.ownerConfig.getTalkStringMap$plugin_autoaccessibility_release(), this.viewId, this.rootId, Integer.valueOf(i16));
        return this;
    }

    public final ViewSetter desc(l callback) {
        o.g(callback, "callback");
        this.descCallback = callback;
        return this;
    }
}
