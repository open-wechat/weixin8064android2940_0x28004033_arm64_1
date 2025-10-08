package com.tencent.kinda.framework.app;

import com.tencent.kinda.gen.KLogService;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class KLogServiceImpl implements KLogService {
    @Override // com.tencent.kinda.gen.KLogService
    public void debug(String str, String str2) {
    }

    @Override // com.tencent.kinda.gen.KLogService
    public void error(String str, String str2) {
        m2.e(str, str2, null);
    }

    @Override // com.tencent.kinda.gen.KLogService
    public void info(String str, String str2) {
        m2.j(str, str2, null);
    }

    @Override // com.tencent.kinda.gen.KLogService
    public void verbose(String str, String str2) {
    }

    @Override // com.tencent.kinda.gen.KLogService
    public void warning(String str, String str2) {
        m2.s(str, str2, null);
    }
}
