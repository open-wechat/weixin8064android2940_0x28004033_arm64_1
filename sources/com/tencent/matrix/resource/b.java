package com.tencent.matrix.resource;

import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static Pair f34350a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f34351b;

    public static void a(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            b(viewGroup.getChildAt(i16));
        }
    }

    public static void b(View view) {
        LinearLayout linearLayout;
        Drawable dividerDrawable;
        FrameLayout frameLayout;
        Drawable foreground;
        if (view == null || view.getContext() == null) {
            return;
        }
        boolean zIsClickable = view.isClickable();
        boolean zIsLongClickable = view.isLongClickable();
        try {
            view.setOnClickListener(null);
        } catch (Throwable unused) {
        }
        try {
            view.setOnCreateContextMenuListener(null);
        } catch (Throwable unused2) {
        }
        try {
            view.setOnFocusChangeListener(null);
        } catch (Throwable unused3) {
        }
        try {
            view.setOnKeyListener(null);
        } catch (Throwable unused4) {
        }
        try {
            view.setOnLongClickListener(null);
        } catch (Throwable unused5) {
        }
        try {
            view.setOnClickListener(null);
        } catch (Throwable unused6) {
        }
        try {
            view.setOnTouchListener(null);
        } catch (Throwable unused7) {
        }
        if (view.getBackground() != null) {
            view.addOnAttachStateChangeListener(new a());
        }
        view.setClickable(zIsClickable);
        view.setLongClickable(zIsLongClickable);
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                drawable.setCallback(null);
            }
            imageView.setImageDrawable(null);
        }
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            for (Drawable drawable2 : textView.getCompoundDrawables()) {
                if (drawable2 != null) {
                    drawable2.setCallback(null);
                }
            }
            textView.setCompoundDrawables(null, null, null, null);
            textView.setOnEditorActionListener(null);
            textView.setKeyListener(null);
            textView.setMovementMethod(null);
            if (textView instanceof EditText) {
                try {
                    textView.setHint("");
                    Field declaredField = TextView.class.getDeclaredField("mListeners");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(textView);
                    if (obj instanceof ArrayList) {
                        ((ArrayList) obj).clear();
                    }
                } catch (Throwable unused8) {
                }
            }
        }
        if (view instanceof ProgressBar) {
            ProgressBar progressBar = (ProgressBar) view;
            Drawable progressDrawable = progressBar.getProgressDrawable();
            if (progressDrawable != null) {
                progressBar.setProgressDrawable(null);
                progressDrawable.setCallback(null);
            }
            Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
            if (indeterminateDrawable != null) {
                progressBar.setIndeterminateDrawable(null);
                indeterminateDrawable.setCallback(null);
            }
        }
        if (view instanceof ListView) {
            ListView listView = (ListView) view;
            Drawable selector = listView.getSelector();
            if (selector != null) {
                selector.setCallback(null);
            }
            try {
                if (listView.getAdapter() != null) {
                    listView.setAdapter((ListAdapter) null);
                }
            } catch (Throwable unused9) {
            }
            try {
                listView.setOnScrollListener(null);
            } catch (Throwable unused10) {
            }
            try {
                listView.setOnItemClickListener(null);
            } catch (Throwable unused11) {
            }
            try {
                listView.setOnItemLongClickListener(null);
            } catch (Throwable unused12) {
            }
            try {
                listView.setOnItemSelectedListener(null);
            } catch (Throwable unused13) {
            }
        }
        if ((view instanceof FrameLayout) && (foreground = (frameLayout = (FrameLayout) view).getForeground()) != null) {
            foreground.setCallback(null);
            frameLayout.setForeground(null);
        }
        if ((view instanceof LinearLayout) && (dividerDrawable = (linearLayout = (LinearLayout) view).getDividerDrawable()) != null) {
            dividerDrawable.setCallback(null);
            linearLayout.setDividerDrawable(null);
        }
        if (view instanceof ViewGroup) {
            a((ViewGroup) view);
        }
    }
}
