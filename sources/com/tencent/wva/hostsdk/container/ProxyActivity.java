package com.tencent.wva.hostsdk.container;

import com.tencent.shadow.core.runtime.container.PluginContainerActivity;

/* loaded from: classes14.dex */
public class ProxyActivity extends PluginContainerActivity {
    @Override // com.tencent.shadow.core.runtime.container.PluginContainerActivity
    public String getDelegateProviderKey() {
        return "HostProcess";
    }
}
