package com.google.android.gms.ads.identifier;

import android.net.Uri;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: classes8.dex */
final class zza extends Thread {
    private final /* synthetic */ Map zzl;

    public zza(AdvertisingIdClient advertisingIdClient, Map map) {
        this.zzl = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        new zzc();
        Map map = this.zzl;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        String string = builderBuildUpon.build().toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    new StringBuilder(String.valueOf(string).length() + 65);
                }
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException e16) {
            e = e16;
            new StringBuilder(String.valueOf(string).length() + 27 + String.valueOf(e.getMessage()).length());
        } catch (IndexOutOfBoundsException e17) {
            new StringBuilder(String.valueOf(string).length() + 32 + String.valueOf(e17.getMessage()).length());
        } catch (RuntimeException e18) {
            e = e18;
            new StringBuilder(String.valueOf(string).length() + 27 + String.valueOf(e.getMessage()).length());
        }
    }
}
