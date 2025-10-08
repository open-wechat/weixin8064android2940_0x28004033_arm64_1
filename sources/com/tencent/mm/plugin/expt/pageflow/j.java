package com.tencent.mm.plugin.expt.pageflow;

import com.tencent.mm.autogen.mmdata.rpt.MMKVPageFlowStruct;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class j implements Comparator {
    public j(l lVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((MMKVPageFlowStruct) obj).f55982f, ((MMKVPageFlowStruct) obj2).f55982f);
    }
}
