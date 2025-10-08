package com.tencent.kinda.framework.app;

import com.tencent.kinda.gen.BindCardContext;
import com.tencent.kinda.gen.KAddPayCardService;

/* loaded from: classes12.dex */
public class KindaAddPayCardServiceImpl implements KAddPayCardService {
    @Override // com.tencent.kinda.gen.KAddPayCardService
    public boolean clearBindCardProcess() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KAddPayCardService
    public BindCardContext enterBindCardProcess(int i16) {
        return new BindCardContext();
    }

    @Override // com.tencent.kinda.gen.KAddPayCardService
    public String getBanBindCardTitle() {
        return "todo: @zhihongwang";
    }

    @Override // com.tencent.kinda.gen.KAddPayCardService
    public boolean isBanBindCard() {
        return false;
    }
}
