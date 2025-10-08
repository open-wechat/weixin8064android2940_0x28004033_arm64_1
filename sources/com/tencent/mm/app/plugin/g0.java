package com.tencent.mm.app.plugin;

import com.tencent.mm.app.plugin.URISpanHandlerSet;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes7.dex */
public @interface g0 {
    URISpanHandlerSet.PRIORITY priority() default URISpanHandlerSet.PRIORITY.NORMAL;
}
