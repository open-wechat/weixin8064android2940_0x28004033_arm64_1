package androidx.preference;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.m1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public abstract class PreferenceDialogFragmentCompat extends DialogFragment implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public DialogPreference f7443d;

    /* renamed from: e */
    public CharSequence f7444e;

    /* renamed from: f */
    public CharSequence f7445f;

    /* renamed from: g */
    public CharSequence f7446g;

    /* renamed from: h */
    public CharSequence f7447h;

    /* renamed from: i */
    public int f7448i;

    /* renamed from: m */
    public BitmapDrawable f7449m;

    /* renamed from: n */
    public int f7450n;

    public DialogPreference O() {
        if (this.f7443d == null) {
            this.f7443d = (DialogPreference) ((PreferenceFragmentCompat) ((e) getTargetFragment())).N(getArguments().getString("key"));
        }
        return this.f7443d;
    }

    public void P(View view) {
        int i16;
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.f7447h;
            if (TextUtils.isEmpty(charSequence)) {
                i16 = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i16 = 0;
            }
            if (viewFindViewById.getVisibility() != i16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "androidx/preference/PreferenceDialogFragmentCompat", "onBindDialogView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "androidx/preference/PreferenceDialogFragmentCompat", "onBindDialogView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public abstract void S(boolean z16);

    public void T(androidx.appcompat.app.l lVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f7450n = i16;
    }

    @Override // androidx.fragment.app.DialogFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m1 targetFragment = getTargetFragment();
        if (!(targetFragment instanceof e)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        e eVar = (e) targetFragment;
        String string = getArguments().getString("key");
        if (bundle != null) {
            this.f7444e = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.f7445f = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.f7446g = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.f7447h = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.f7448i = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.f7449m = new BitmapDrawable(getResources(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) ((PreferenceFragmentCompat) eVar).N(string);
        this.f7443d = dialogPreference;
        this.f7444e = dialogPreference.R;
        this.f7445f = dialogPreference.U;
        this.f7446g = dialogPreference.V;
        this.f7447h = dialogPreference.S;
        this.f7448i = dialogPreference.W;
        Drawable drawable = dialogPreference.T;
        if (drawable == null || (drawable instanceof BitmapDrawable)) {
            this.f7449m = (BitmapDrawable) drawable;
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(intrinsicHeight));
        arrayList.add(Integer.valueOf(intrinsicWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "androidx/preference/PreferenceDialogFragmentCompat", "onCreate", "(Landroid/os/Bundle;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "androidx/preference/PreferenceDialogFragmentCompat", "onCreate", "(Landroid/os/Bundle;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.f7449m = new BitmapDrawable(getResources(), bitmapCreateBitmap);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity activity = getActivity();
        this.f7450n = -2;
        androidx.appcompat.app.l lVar = new androidx.appcompat.app.l(activity);
        CharSequence charSequence = this.f7444e;
        androidx.appcompat.app.h hVar = lVar.f5045a;
        hVar.f4984d = charSequence;
        hVar.f4983c = this.f7449m;
        hVar.f4987g = this.f7445f;
        hVar.f4988h = this;
        hVar.f4989i = this.f7446g;
        hVar.f4990j = this;
        int i16 = this.f7448i;
        View viewInflate = i16 != 0 ? LayoutInflater.from(activity).inflate(i16, (ViewGroup) null) : null;
        if (viewInflate != null) {
            P(viewInflate);
            hVar.f4996p = viewInflate;
        } else {
            hVar.f4986f = this.f7447h;
        }
        T(lVar);
        androidx.appcompat.app.m mVarA = lVar.a();
        if (this instanceof EditTextPreferenceDialogFragmentCompat) {
            mVarA.getWindow().setSoftInputMode(5);
        }
        return mVarA;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        S(this.f7450n == -1);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.f7444e);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.f7445f);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.f7446g);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.f7447h);
        bundle.putInt("PreferenceDialogFragment.layout", this.f7448i);
        BitmapDrawable bitmapDrawable = this.f7449m;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }
}
