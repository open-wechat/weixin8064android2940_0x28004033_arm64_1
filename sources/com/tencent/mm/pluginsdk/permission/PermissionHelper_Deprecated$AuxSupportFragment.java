package com.tencent.mm.pluginsdk.permission;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import java.util.HashMap;
import pp4.a0;
import s.e;

/* loaded from: classes6.dex */
public final class PermissionHelper_Deprecated$AuxSupportFragment extends HellAndroidXFragment {
    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (isDetached()) {
            return;
        }
        synchronized (a0.f329706c) {
            e.a(((HashMap) a0.f329707d).remove(Integer.valueOf(i16)));
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i16, strArr, iArr);
        if (isDetached()) {
            return;
        }
        byte[] bArr = a0.f329704a;
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        synchronized (a0.f329704a) {
            e.a(((HashMap) a0.f329705b).remove(Integer.valueOf(i16)));
        }
    }
}
