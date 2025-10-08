package com.tencent.mm.plugin.expt.pageflow;

import com.tencent.mm.autogen.mmdata.rpt.PageFlowDetailStruct;
import java.util.Comparator;

/* loaded from: classes8.dex */
public class o implements Comparator {
    public o(p pVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((PageFlowDetailStruct) obj).f56909i, ((PageFlowDetailStruct) obj2).f56909i);
    }
}
