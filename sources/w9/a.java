package w9;

/* loaded from: classes12.dex */
public abstract class a {
    public static float a(float f16, float f17, float f18, float f19, float f26, float f27) {
        double d16 = f18 - f16;
        double d17 = f19 - f17;
        float fHypot = (float) Math.hypot(d16, d17);
        double d18 = f26 - f16;
        float fHypot2 = (float) Math.hypot(d18, d17);
        double d19 = f27 - f17;
        float fHypot3 = (float) Math.hypot(d18, d19);
        float fHypot4 = (float) Math.hypot(d16, d19);
        return (fHypot <= fHypot2 || fHypot <= fHypot3 || fHypot <= fHypot4) ? (fHypot2 <= fHypot3 || fHypot2 <= fHypot4) ? fHypot3 > fHypot4 ? fHypot3 : fHypot4 : fHypot2 : fHypot;
    }
}
