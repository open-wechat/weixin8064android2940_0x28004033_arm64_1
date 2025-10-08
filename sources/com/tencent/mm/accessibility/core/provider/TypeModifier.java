package com.tencent.mm.accessibility.core.provider;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewTag;
import com.tencent.mm.accessibility.core.ViewTagManager;
import com.tencent.mm.accessibility.type.ViewType;
import di5.l;
import di5.p;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.n0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\f\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/TypeModifier;", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "Landroid/view/View;", "view", "Landroid/view/accessibility/AccessibilityNodeInfo;", "nodeInfo", "Loh5/f0;", "dealNodeInfo", "", "getAuthority", "", "TAG", "Ljava/lang/String;", "BUTTON_CLASS", "TEXTVIEW_CLASS", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class TypeModifier extends Provider {
    public static final int $stable = 0;
    public static final String BUTTON_CLASS = "android.widget.Button";
    public static final TypeModifier INSTANCE;
    public static final String TAG = "MicroMsg.Acc.TypeModifier";
    public static final String TEXTVIEW_CLASS = "android.widget.TextView";

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "", "view", "Landroid/view/View;", "config", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.TypeModifier$1 */
    public static final class AnonymousClass1 extends q implements p {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        @Override // di5.p
        public final List<Integer> invoke(View view, MMBaseAccessibilityConfig config) {
            Set<Integer> setKeySet;
            o.g(view, "view");
            o.g(config, "config");
            Map<Integer, ViewType> map = config.getTypeMap$plugin_autoaccessibility_release().get(Integer.valueOf(view.getId()));
            if (map == null || (setKeySet = map.keySet()) == null) {
                return null;
            }
            return n0.Q0(setKeySet);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.TypeModifier$dealNodeInfo$1 */
    public static final class C01301 extends q implements l {
        final /* synthetic */ AccessibilityNodeInfo $nodeInfo;
        final /* synthetic */ View $view;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        /* renamed from: com.tencent.mm.accessibility.core.provider.TypeModifier$dealNodeInfo$1$WhenMappings */
        /* loaded from: classes.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ViewType.values().length];
                try {
                    iArr[ViewType.Button.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ViewType.TextView.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ViewType.SeekBar.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ViewType.CheckBox.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ViewType.EditText.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01301(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super(1);
            this.$view = view;
            this.$nodeInfo = accessibilityNodeInfo;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            o.g(it, "it");
            Map<Integer, ViewType> map = it.getTypeMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.$view.getId()));
            if (map == null) {
                return Boolean.FALSE;
            }
            View viewFindRoot$plugin_autoaccessibility_release = it.findRoot$plugin_autoaccessibility_release(this.$view, n0.Q0(map.keySet()));
            f0 f0Var = null;
            ViewType viewType = map.get(viewFindRoot$plugin_autoaccessibility_release != null ? Integer.valueOf(viewFindRoot$plugin_autoaccessibility_release.getId()) : null);
            if (viewType == null) {
                viewType = map.get(TypeModifier.INSTANCE.getLayoutId(this.$view));
            }
            if (viewType != null) {
                AccessibilityNodeInfo accessibilityNodeInfo = this.$nodeInfo;
                int i16 = WhenMappings.$EnumSwitchMapping$0[viewType.ordinal()];
                if (i16 == 1) {
                    accessibilityNodeInfo.setClassName(Button.class.getName());
                } else if (i16 == 2) {
                    accessibilityNodeInfo.setClassName(TextView.class.getName());
                } else if (i16 == 3) {
                    accessibilityNodeInfo.setClassName(SeekBar.class.getName());
                } else if (i16 == 4) {
                    accessibilityNodeInfo.setClassName(CheckBox.class.getName());
                } else {
                    if (i16 != 5) {
                        return Boolean.FALSE;
                    }
                    accessibilityNodeInfo.setClassName(EditText.class.getName());
                }
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                TypeModifier.INSTANCE.logMsg(TypeModifier.TAG, this.$view, "findRoot success but not found Type?");
                return Boolean.FALSE;
            }
            ViewTag tagData = ViewTagManager.INSTANCE.getTagData(this.$view);
            if (tagData != null) {
                tagData.setViewType(this.$nodeInfo.getClassName());
            }
            return Boolean.TRUE;
        }
    }

    static {
        TypeModifier typeModifier = new TypeModifier();
        INSTANCE = typeModifier;
        typeModifier.addRootIdMapper$plugin_autoaccessibility_release(AnonymousClass1.INSTANCE);
    }

    private TypeModifier() {
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealNodeInfo(View view, AccessibilityNodeInfo nodeInfo) {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
        getConfig(view, new C01301(view, nodeInfo));
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return 1;
    }
}
