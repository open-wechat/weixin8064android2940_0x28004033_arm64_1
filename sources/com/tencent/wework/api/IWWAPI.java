package com.tencent.wework.api;

import com.tencent.wework.api.model.BaseMessage;

/* loaded from: classes7.dex */
public interface IWWAPI {

    public enum WWAppType {
        WwAppTypeDefault,
        WwAppTypeWxwork,
        WwAppTypeLocal,
        WwAppTypeWxworkWithoutSaas
    }

    boolean a(BaseMessage baseMessage, WWAppType wWAppType);

    boolean b(WWAppType wWAppType);

    boolean c(WWAppType wWAppType);

    String d(WWAppType wWAppType);

    boolean e();
}
