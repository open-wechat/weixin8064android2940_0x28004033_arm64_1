package x3;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class m extends p {
    public static int h(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // x3.p
    public Typeface a(Context context, w3.g gVar, Resources resources, int i16) throws IOException {
        try {
            FontFamily.Builder builder = null;
            for (w3.h hVar : gVar.f388704a) {
                try {
                    Font fontBuild = new Font.Builder(resources, hVar.f388710f).setWeight(hVar.f388706b).setSlant(hVar.f388707c ? 1 : 0).setTtcIndex(hVar.f388709e).setFontVariationSettings(hVar.f388708d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(g(fontFamilyBuild, i16).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // x3.p
    public Typeface b(Context context, CancellationSignal cancellationSignal, d4.n[] nVarArr, int i16) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (d4.n nVar : nVarArr) {
                try {
                    parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(nVar.f208049a, "r", cancellationSignal);
                } catch (IOException unused) {
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(nVar.f208051c).setSlant(nVar.f208052d ? 1 : 0).setTtcIndex(nVar.f208050b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th6) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                        throw th6;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(g(fontFamilyBuild, i16).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // x3.p
    public Typeface c(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // x3.p
    public Typeface d(Context context, Resources resources, int i16, String str, int i17) throws IOException {
        try {
            Font fontBuild = new Font.Builder(resources, i16).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // x3.p
    public d4.n f(d4.n[] nVarArr, int i16) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    public final Font g(FontFamily fontFamily, int i16) {
        FontStyle fontStyle = new FontStyle((i16 & 1) != 0 ? 700 : 400, (i16 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iH = h(fontStyle, font.getStyle());
        for (int i17 = 1; i17 < fontFamily.getSize(); i17++) {
            Font font2 = fontFamily.getFont(i17);
            int iH2 = h(fontStyle, font2.getStyle());
            if (iH2 < iH) {
                font = font2;
                iH = iH2;
            }
        }
        return font;
    }
}
