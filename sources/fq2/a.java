package fq2;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import java.util.Map;

/* loaded from: classes10.dex */
public interface a extends wg0.a {
    boolean A7(boolean z16, boolean z17, Bundle bundle);

    void D(OpenFingerPrintAuthEvent openFingerPrintAuthEvent, int i16);

    Map D4();

    boolean D6();

    boolean H6();

    int L1(c cVar, int i16, int i17);

    void N7();

    int f3(c cVar, int i16, boolean z16);

    boolean h1();

    boolean i6();

    boolean isRoot();

    boolean l0();

    boolean r9();

    Map t();

    int type();

    boolean u();

    void userCancel();

    void v6(Context context);

    boolean v9();

    boolean w2();

    String x9();
}
