package gf5;

/* loaded from: classes2.dex */
public enum e implements com.tencent.mm.protobuf.h {
    ADD_PRODUCT_SHOP_BAG_TYPE_DISABLE(0),
    ADD_PRODUCT_SHOP_BAG_TYPE_DIRECT(1),
    ADD_PRODUCT_SHOP_BAG_TYPE_SELECT_SKU_PAGE(2),
    ADD_PRODUCT_SHOP_BAG_TYPE_SALE_OUT(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f239455d;

    e(int i16) {
        this.f239455d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f239455d;
    }
}
