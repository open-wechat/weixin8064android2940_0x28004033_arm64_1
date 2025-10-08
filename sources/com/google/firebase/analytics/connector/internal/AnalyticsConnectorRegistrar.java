package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import java.util.Collections;
import java.util.List;
import na.b;
import pa.a;

/* loaded from: classes11.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Collections.singletonList(Component.builder(a.class).add(Dependency.required(b.class)).add(Dependency.required(Context.class)).factory(qa.a.f334024a).build());
    }
}
