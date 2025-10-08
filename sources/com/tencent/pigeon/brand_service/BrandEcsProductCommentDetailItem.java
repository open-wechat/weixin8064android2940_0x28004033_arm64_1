package com.tencent.pigeon.brand_service;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/pigeon/brand_service/BrandEcsProductCommentDetailItem;", "", "fakeNativeWeAppItem", "Lcom/tencent/pigeon/brand_service/BrandEcsProductShareWeappItem;", "messageExtraData", "", "(Lcom/tencent/pigeon/brand_service/BrandEcsProductShareWeappItem;Ljava/lang/String;)V", "getFakeNativeWeAppItem", "()Lcom/tencent/pigeon/brand_service/BrandEcsProductShareWeappItem;", "getMessageExtraData", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BrandEcsProductCommentDetailItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BrandEcsProductShareWeappItem fakeNativeWeAppItem;
    private final String messageExtraData;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/brand_service/BrandEcsProductCommentDetailItem$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/brand_service/BrandEcsProductCommentDetailItem;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BrandEcsProductCommentDetailItem fromList(List<? extends Object> list) {
            o.g(list, "list");
            List<? extends Object> list2 = (List) list.get(0);
            return new BrandEcsProductCommentDetailItem(list2 != null ? BrandEcsProductShareWeappItem.INSTANCE.fromList(list2) : null, (String) list.get(1));
        }
    }

    public BrandEcsProductCommentDetailItem() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ BrandEcsProductCommentDetailItem copy$default(BrandEcsProductCommentDetailItem brandEcsProductCommentDetailItem, BrandEcsProductShareWeappItem brandEcsProductShareWeappItem, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            brandEcsProductShareWeappItem = brandEcsProductCommentDetailItem.fakeNativeWeAppItem;
        }
        if ((i16 & 2) != 0) {
            str = brandEcsProductCommentDetailItem.messageExtraData;
        }
        return brandEcsProductCommentDetailItem.copy(brandEcsProductShareWeappItem, str);
    }

    /* renamed from: component1, reason: from getter */
    public final BrandEcsProductShareWeappItem getFakeNativeWeAppItem() {
        return this.fakeNativeWeAppItem;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMessageExtraData() {
        return this.messageExtraData;
    }

    public final BrandEcsProductCommentDetailItem copy(BrandEcsProductShareWeappItem fakeNativeWeAppItem, String messageExtraData) {
        return new BrandEcsProductCommentDetailItem(fakeNativeWeAppItem, messageExtraData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrandEcsProductCommentDetailItem)) {
            return false;
        }
        BrandEcsProductCommentDetailItem brandEcsProductCommentDetailItem = (BrandEcsProductCommentDetailItem) other;
        return o.b(this.fakeNativeWeAppItem, brandEcsProductCommentDetailItem.fakeNativeWeAppItem) && o.b(this.messageExtraData, brandEcsProductCommentDetailItem.messageExtraData);
    }

    public final BrandEcsProductShareWeappItem getFakeNativeWeAppItem() {
        return this.fakeNativeWeAppItem;
    }

    public final String getMessageExtraData() {
        return this.messageExtraData;
    }

    public int hashCode() {
        BrandEcsProductShareWeappItem brandEcsProductShareWeappItem = this.fakeNativeWeAppItem;
        int iHashCode = (brandEcsProductShareWeappItem == null ? 0 : brandEcsProductShareWeappItem.hashCode()) * 31;
        String str = this.messageExtraData;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[2];
        BrandEcsProductShareWeappItem brandEcsProductShareWeappItem = this.fakeNativeWeAppItem;
        objArr[0] = brandEcsProductShareWeappItem != null ? brandEcsProductShareWeappItem.toList() : null;
        objArr[1] = this.messageExtraData;
        return c0.i(objArr);
    }

    public String toString() {
        return "BrandEcsProductCommentDetailItem(fakeNativeWeAppItem=" + this.fakeNativeWeAppItem + ", messageExtraData=" + this.messageExtraData + ')';
    }

    public BrandEcsProductCommentDetailItem(BrandEcsProductShareWeappItem brandEcsProductShareWeappItem, String str) {
        this.fakeNativeWeAppItem = brandEcsProductShareWeappItem;
        this.messageExtraData = str;
    }

    public /* synthetic */ BrandEcsProductCommentDetailItem(BrandEcsProductShareWeappItem brandEcsProductShareWeappItem, String str, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : brandEcsProductShareWeappItem, (i16 & 2) != 0 ? null : str);
    }
}
