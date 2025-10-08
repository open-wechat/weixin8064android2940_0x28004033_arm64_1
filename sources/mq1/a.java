package mq1;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes12.dex */
public @interface a {
    String cgiPath();

    int[] clientLogId();

    int cmdId();

    int retryCnt();

    int[] serverLogId();
}
