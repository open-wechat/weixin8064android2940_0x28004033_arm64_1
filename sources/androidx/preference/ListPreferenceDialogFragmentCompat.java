package androidx.preference;

import android.os.Bundle;

/* loaded from: classes12.dex */
public class ListPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {

    /* renamed from: o, reason: collision with root package name */
    public int f7414o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence[] f7415p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence[] f7416q;

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public void S(boolean z16) {
        int i16;
        ListPreference listPreference = (ListPreference) O();
        if (!z16 || (i16 = this.f7414o) < 0) {
            return;
        }
        String string = this.f7416q[i16].toString();
        if (listPreference.c(string)) {
            listPreference.L(string);
        }
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public void T(androidx.appcompat.app.l lVar) {
        CharSequence[] charSequenceArr = this.f7415p;
        int i16 = this.f7414o;
        i iVar = new i(this);
        androidx.appcompat.app.h hVar = lVar.f5045a;
        hVar.f4993m = charSequenceArr;
        hVar.f4995o = iVar;
        hVar.f5000t = i16;
        hVar.f4999s = true;
        hVar.f4987g = null;
        hVar.f4988h = null;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f7414o = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.f7415p = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.f7416q = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) O();
        if (listPreference.X == null || (charSequenceArr = listPreference.Y) == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        String str = listPreference.Z;
        int i16 = -1;
        if (str != null && charSequenceArr != null) {
            int length = charSequenceArr.length - 1;
            while (true) {
                if (length < 0) {
                    break;
                }
                if (charSequenceArr[length].equals(str)) {
                    i16 = length;
                    break;
                }
                length--;
            }
        }
        this.f7414o = i16;
        this.f7415p = listPreference.X;
        this.f7416q = charSequenceArr;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.f7414o);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.f7415p);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.f7416q);
    }
}
