package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118423d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(FinderFeedSearchUI finderFeedSearchUI) {
        super(2);
        this.f118423d = finderFeedSearchUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        DataBuffer dataBuffer;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        FinderFeedSearchUI finderFeedSearchUI = this.f118423d;
        DataBuffer dataBuffer2 = finderFeedSearchUI.f118119z;
        int size = dataBuffer2 != null ? dataBuffer2.size() : 0;
        if (iIntValue2 >= size) {
            iIntValue2 = size - 1;
        } else if (iIntValue2 < iIntValue) {
            iIntValue2 = iIntValue;
        }
        if (iIntValue < 0 || (dataBuffer = finderFeedSearchUI.f118119z) == null) {
            return null;
        }
        return new LinkedList(ph5.n0.A0(dataBuffer, new ji5.k(iIntValue, iIntValue2)));
    }
}
