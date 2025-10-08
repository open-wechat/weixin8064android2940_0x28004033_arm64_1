package com.tencent.mm.plugin.report.service;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class d0 implements t6 {
    @Override // com.tencent.mm.vfs.t6
    public boolean accept(r6 r6Var) {
        return Pattern.matches("cpu[0-9]", r6Var.getName());
    }
}
