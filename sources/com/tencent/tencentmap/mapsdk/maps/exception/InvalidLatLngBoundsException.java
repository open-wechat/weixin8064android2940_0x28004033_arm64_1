package com.tencent.tencentmap.mapsdk.maps.exception;

/* loaded from: classes6.dex */
public class InvalidLatLngBoundsException extends RuntimeException {
    public InvalidLatLngBoundsException(int i16) {
        super("Cannot create a LatLngBounds from " + i16 + " items");
    }
}
