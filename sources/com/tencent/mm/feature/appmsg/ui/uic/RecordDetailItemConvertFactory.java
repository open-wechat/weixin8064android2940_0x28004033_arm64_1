package com.tencent.mm.feature.appmsg.ui.uic;

import c75.s;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import dt.m;
import dt.o1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rs.b;
import rs.f;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\f\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/feature/appmsg/ui/uic/RecordDetailItemConvertFactory;", "Lc75/s;", "", "type", "Ldt/m;", "getItemConvert", "Lrs/f;", "uiParams", "Lrs/f;", "Lcom/tencent/mm/plugin/mvvmlist/MvvmList;", "Lrs/b;", "mvvmList", "Lcom/tencent/mm/plugin/mvvmlist/MvvmList;", "<init>", "(Lrs/f;Lcom/tencent/mm/plugin/mvvmlist/MvvmList;)V", "feature-appmsg_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RecordDetailItemConvertFactory implements s {
    private final MvvmList<b> mvvmList;
    private final f uiParams;

    public RecordDetailItemConvertFactory(f uiParams, MvvmList<b> mvvmList) {
        o.g(uiParams, "uiParams");
        o.g(mvvmList, "mvvmList");
        this.uiParams = uiParams;
        this.mvvmList = mvvmList;
    }

    @Override // c75.s
    public m getItemConvert(int type) {
        return o1.f215895a.a(type, this.uiParams, this.mvvmList);
    }
}
