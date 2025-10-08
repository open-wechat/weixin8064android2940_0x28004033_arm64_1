package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public abstract class j3 {
    public static final boolean a(float[] invertTo, float[] other) {
        kotlin.jvm.internal.o.g(invertTo, "$this$invertTo");
        kotlin.jvm.internal.o.g(other, "other");
        float f16 = invertTo[0];
        float f17 = invertTo[1];
        float f18 = invertTo[2];
        float f19 = invertTo[3];
        float f26 = invertTo[4];
        float f27 = invertTo[5];
        float f28 = invertTo[6];
        float f29 = invertTo[7];
        float f36 = invertTo[8];
        float f37 = invertTo[9];
        float f38 = invertTo[10];
        float f39 = invertTo[11];
        float f46 = invertTo[12];
        float f47 = invertTo[13];
        float f48 = invertTo[14];
        float f49 = invertTo[15];
        float f56 = (f16 * f27) - (f17 * f26);
        float f57 = (f16 * f28) - (f18 * f26);
        float f58 = (f16 * f29) - (f19 * f26);
        float f59 = (f17 * f28) - (f18 * f27);
        float f66 = (f17 * f29) - (f19 * f27);
        float f67 = (f18 * f29) - (f19 * f28);
        float f68 = (f36 * f47) - (f37 * f46);
        float f69 = (f36 * f48) - (f38 * f46);
        float f76 = (f36 * f49) - (f39 * f46);
        float f77 = (f37 * f48) - (f38 * f47);
        float f78 = (f37 * f49) - (f39 * f47);
        float f79 = (f38 * f49) - (f39 * f48);
        float f86 = (((((f56 * f79) - (f57 * f78)) + (f58 * f77)) + (f59 * f76)) - (f66 * f69)) + (f67 * f68);
        if (f86 == 0.0f) {
            return false;
        }
        float f87 = 1.0f / f86;
        other[0] = (((f27 * f79) - (f28 * f78)) + (f29 * f77)) * f87;
        other[1] = ((((-f17) * f79) + (f18 * f78)) - (f19 * f77)) * f87;
        other[2] = (((f47 * f67) - (f48 * f66)) + (f49 * f59)) * f87;
        other[3] = ((((-f37) * f67) + (f38 * f66)) - (f39 * f59)) * f87;
        float f88 = -f26;
        other[4] = (((f88 * f79) + (f28 * f76)) - (f29 * f69)) * f87;
        other[5] = (((f79 * f16) - (f18 * f76)) + (f19 * f69)) * f87;
        float f89 = -f46;
        other[6] = (((f89 * f67) + (f48 * f58)) - (f49 * f57)) * f87;
        other[7] = (((f67 * f36) - (f38 * f58)) + (f39 * f57)) * f87;
        other[8] = (((f26 * f78) - (f27 * f76)) + (f29 * f68)) * f87;
        other[9] = ((((-f16) * f78) + (f76 * f17)) - (f19 * f68)) * f87;
        other[10] = (((f46 * f66) - (f47 * f58)) + (f49 * f56)) * f87;
        other[11] = ((((-f36) * f66) + (f58 * f37)) - (f39 * f56)) * f87;
        other[12] = (((f88 * f77) + (f27 * f69)) - (f28 * f68)) * f87;
        other[13] = (((f16 * f77) - (f17 * f69)) + (f18 * f68)) * f87;
        other[14] = (((f89 * f59) + (f47 * f57)) - (f48 * f56)) * f87;
        other[15] = (((f36 * f59) - (f37 * f57)) + (f38 * f56)) * f87;
        return true;
    }
}
