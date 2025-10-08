package com.tencent.mm.plugin.component.editor;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class s1 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44514sl);
        configHelperRoot.view(R.id.d88).desc(R.string.f45770bz);
        configHelperRoot.view(R.id.d86).desc(R.string.f45773c2);
        configHelperRoot.view(R.id.d87).desc(R.string.by);
        configHelperRoot.view(R.id.d89).desc(R.string.f45771c0);
        configHelperRoot.view(R.id.d8_).desc(R.string.f45774c3);
        configHelperRoot.view(R.id.d8a).desc(R.string.f45772c1);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.f44514sl);
        configHelperRoot2.view(R.id.pog).desc(R.string.f47040bu4).disableChildren();
        configHelperRoot2.view(R.id.po_).desc(R.string.f47036bu0).disableChildren();
        configHelperRoot2.view(R.id.poe).desc(R.string.f47037bu1).disableChildren();
        configHelperRoot2.view(R.id.pof).desc(R.string.f47038bu2).disableChildren();
        configHelperRoot2.view(R.id.jqt).desc(R.string.f47039bu3).disableChildren();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.layout.a5n);
        ViewSetter viewSetterDesc = configHelperRoot3.view(R.id.d68).desc(R.string.f45770bz);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType).clickAs(R.id.d67).disableChildren();
        configHelperRoot3.view(R.id.f43687oy4).desc(R.string.f45773c2).type(viewType).disableChildren();
        configHelperRoot3.view(R.id.kea).type(viewType).desc(new r1(this));
    }
}
