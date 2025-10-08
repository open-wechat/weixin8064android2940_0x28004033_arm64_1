package mq1;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes14.dex */
public @interface b {
    qq1.a bizGroupId();

    qq1.c pageId();

    int policy();

    int routeRule();
}
