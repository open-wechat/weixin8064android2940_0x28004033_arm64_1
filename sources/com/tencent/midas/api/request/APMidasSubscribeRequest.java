package com.tencent.midas.api.request;

/* loaded from: classes14.dex */
public class APMidasSubscribeRequest extends APMidasMonthRequest {
    private static final long serialVersionUID = 6111439524338439638L;
    public int gameLogo = 0;
    public String productId = "";

    @Override // com.tencent.midas.api.request.APMidasMonthRequest
    public int getGameLogo() {
        return this.gameLogo;
    }

    public String getProductId() {
        return this.productId;
    }

    @Override // com.tencent.midas.api.request.APMidasMonthRequest
    public void setGameLogo(int i16) {
        this.gameLogo = i16;
    }

    public void setProductId(String str) {
        this.productId = str;
    }
}
