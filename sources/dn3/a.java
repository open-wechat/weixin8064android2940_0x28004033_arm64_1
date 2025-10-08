package dn3;

import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import xc5.c;

/* loaded from: classes13.dex */
public class a extends c {
    public void q() {
        m2.j("MicroMsg.WxScanCamera", String.format("closeFlash, camera: %s, isPreviewing: %s", this.f422471a, Boolean.valueOf(this.f422473c)), null);
        if (this.f422471a == null || !this.f422473c) {
            return;
        }
        try {
            this.f422480j = false;
            Camera.Parameters parameters = this.f422471a.getParameters();
            List<String> supportedFlashModes = parameters.getSupportedFlashModes();
            if (supportedFlashModes == null || !supportedFlashModes.contains("off")) {
                m2.j("MicroMsg.WxScanCamera", "camera not support close flash!!", null);
            } else {
                parameters.setFlashMode("off");
                this.f422471a.setParameters(parameters);
                m2.j("MicroMsg.WxScanCamera", "close flash", null);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WxScanCamera", "closeFlash error: " + e16.getMessage(), null);
        }
    }

    public void r(boolean z16) {
        try {
            Camera camera = this.f422471a;
            if (camera != null) {
                Camera.Parameters parameters = camera.getParameters();
                String str = parameters.get("zoom-supported");
                if (!(str == null || str.length() == 0) && Boolean.parseBoolean(str)) {
                    List<Integer> zoomRatios = parameters.getZoomRatios();
                    if (zoomRatios != null && zoomRatios.size() > 0) {
                        if (z16) {
                            int size = zoomRatios.size() / 5;
                            this.f422483m = size;
                            if (zoomRatios.get(size).intValue() > 150) {
                                this.f422483m = h(zoomRatios, 150);
                            }
                        } else {
                            this.f422483m = 0;
                        }
                        int size2 = (int) (zoomRatios.size() / 1.5d);
                        this.f422484n = size2;
                        int i16 = this.f422483m;
                        if (size2 < i16) {
                            this.f422484n = i16;
                        } else if (zoomRatios.get(size2).intValue() > 400) {
                            this.f422484n = h(zoomRatios, 400);
                        }
                        m2.j("MicroMsg.WxScanCamera", "default zoom:%d,default ratio:%d,max zoom:%d,max ratio:%d", Integer.valueOf(this.f422483m), zoomRatios.get(this.f422483m), Integer.valueOf(this.f422484n), zoomRatios.get(this.f422484n));
                        return;
                    }
                    return;
                }
                m2.j("MicroMsg.WxScanCamera", "not support zoom", null);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WxScanCamera", "init zoom exception! " + e16.getMessage(), null);
        }
    }

    public boolean s() {
        int i16;
        List<String> supportedFlashModes;
        if (this.f422481k < 0) {
            if (this.f422471a == null || !this.f422473c) {
                i16 = 0;
                this.f422481k = i16;
            } else {
                try {
                    supportedFlashModes = this.f422471a.getParameters().getSupportedFlashModes();
                } catch (Exception e16) {
                    m2.e("MicroMsg.WxScanCamera", "isFlashSupported error: " + e16.getMessage(), null);
                }
                if (supportedFlashModes == null || !supportedFlashModes.contains("torch")) {
                    m2.j("MicroMsg.WxScanCamera", "camera not support flash!!", null);
                    i16 = 0;
                    this.f422481k = i16;
                } else {
                    i16 = 1;
                    this.f422481k = i16;
                }
            }
        }
        return this.f422481k == 1;
    }

    public void t() {
        m2.j("MicroMsg.WxScanCamera", String.format("openFlash, camera: %s, isPreviewing: %s", this.f422471a, Boolean.valueOf(this.f422473c)), null);
        if (this.f422471a == null || !this.f422473c) {
            return;
        }
        try {
            this.f422480j = true;
            Camera.Parameters parameters = this.f422471a.getParameters();
            List<String> supportedFlashModes = parameters.getSupportedFlashModes();
            if (supportedFlashModes == null || !supportedFlashModes.contains("torch")) {
                m2.j("MicroMsg.WxScanCamera", "camera not support flash!!", null);
            } else {
                parameters.setFlashMode("torch");
                this.f422471a.setParameters(parameters);
                m2.j("MicroMsg.WxScanCamera", "open flash", null);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WxScanCamera", "openFlash error: " + e16.getMessage(), null);
        }
    }

    public void u() {
        try {
            m2.j("MicroMsg.WxScanCamera", "set picture focus", null);
            Camera.Parameters parameters = this.f422471a.getParameters();
            if (parameters == null) {
                m2.s("MicroMsg.WxScanCamera", "camera parameters is null", null);
                return;
            }
            List<String> supportedFocusModes = parameters.getSupportedFocusModes();
            if (supportedFocusModes != null) {
                supportedFocusModes.size();
                for (String str : supportedFocusModes) {
                }
                if (supportedFocusModes.contains("continuous-picture")) {
                    parameters.setFocusMode("continuous-picture");
                } else if (supportedFocusModes.contains("continuous-video")) {
                    parameters.setFocusMode("continuous-video");
                } else if (supportedFocusModes.contains("auto")) {
                    parameters.setFocusMode("auto");
                }
                this.f422471a.setParameters(parameters);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WxScanCamera", "setPictureFocus error: %s", e16.getMessage());
        }
    }
}
