package com.tencent.mm.mm7zip;

/* loaded from: classes7.dex */
public enum ExtractOperationResult {
    OK,
    UNSUPPORTEDMETHOD,
    DATAERROR,
    CRCERROR,
    UNAVAILABLE,
    UNEXPECTED_END,
    DATA_AFTER_END,
    IS_NOT_ARC,
    HEADERS_ERROR,
    WRONG_PASSWORD,
    UNKNOWN_OPERATION_RESULT;

    public static ExtractOperationResult getOperationResult(int i16) {
        return (i16 < 0 || i16 >= values().length) ? UNKNOWN_OPERATION_RESULT : values()[i16];
    }
}
