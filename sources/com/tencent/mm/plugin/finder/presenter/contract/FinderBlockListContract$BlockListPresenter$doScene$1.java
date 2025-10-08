package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract;
import com.tencent.mm.protocal.protobuf.FinderContact;
import di5.l;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import sf2.i0;
import wq4.mz0;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lwq4/mz0;", "it", "Loh5/f0;", "invoke", "(Lwq4/mz0;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class FinderBlockListContract$BlockListPresenter$doScene$1 extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ FinderBlockListContract.BlockListPresenter f115655d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderBlockListContract$BlockListPresenter$doScene$1(FinderBlockListContract.BlockListPresenter blockListPresenter) {
        super(1);
        this.f115655d = blockListPresenter;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        mz0 it = (mz0) obj;
        o.g(it, "it");
        ArrayList arrayList = new ArrayList();
        LinkedList<FinderContact> list = it.getList(1);
        if (list != null) {
            for (FinderContact finderContact : list) {
                o.d(finderContact);
                arrayList.add(new i0(finderContact));
            }
        }
        FinderBlockListContract.BlockListPresenter blockListPresenter = this.f115655d;
        FinderBlockListContract.BlockListViewCallback blockListViewCallback = blockListPresenter.f115652e;
        if (blockListViewCallback != null) {
            blockListViewCallback.g(arrayList, blockListPresenter.f115654g == null);
        }
        blockListPresenter.f115654g = it.getByteString(2);
        return f0.f319900a;
    }
}
