package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class k2 extends k4.f implements View.OnClickListener {
    public static final /* synthetic */ int E = 0;
    public int A;
    public int B;
    public int C;
    public int D;

    /* renamed from: r */
    public final SearchView f5487r;

    /* renamed from: s */
    public final SearchableInfo f5488s;

    /* renamed from: t */
    public final Context f5489t;

    /* renamed from: u */
    public final WeakHashMap f5490u;

    /* renamed from: v */
    public final int f5491v;

    /* renamed from: w */
    public int f5492w;

    /* renamed from: x */
    public ColorStateList f5493x;

    /* renamed from: y */
    public int f5494y;

    /* renamed from: z */
    public int f5495z;

    public k2(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f5492w = 1;
        this.f5494y = -1;
        this.f5495z = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.D = -1;
        this.f5487r = searchView;
        this.f5488s = searchableInfo;
        this.f5491v = searchView.getSuggestionCommitIconResId();
        this.f5489t = context;
        this.f5490u = weakHashMap;
    }

    public static String k(Cursor cursor, int i16) {
        if (i16 == -1) {
            return null;
        }
        try {
            return cursor.getString(i16);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0125  */
    @Override // k4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.View r21, android.content.Context r22, android.database.Cursor r23) throws android.content.pm.PackageManager.NameNotFoundException, java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.k2.a(android.view.View, android.content.Context, android.database.Cursor):void");
    }

    @Override // k4.c
    public void c(Cursor cursor) {
        try {
            super.c(cursor);
            if (cursor != null) {
                this.f5494y = cursor.getColumnIndex("suggest_text_1");
                this.f5495z = cursor.getColumnIndex("suggest_text_2");
                this.A = cursor.getColumnIndex("suggest_text_2_url");
                this.B = cursor.getColumnIndex("suggest_icon_1");
                this.C = cursor.getColumnIndex("suggest_icon_2");
                this.D = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // k4.c
    public CharSequence d(Cursor cursor) {
        String strK;
        String strK2;
        if (cursor == null) {
            return null;
        }
        String strK3 = k(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strK3 != null) {
            return strK3;
        }
        SearchableInfo searchableInfo = this.f5488s;
        if (searchableInfo.shouldRewriteQueryFromData() && (strK2 = k(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strK2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strK = k(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strK;
    }

    @Override // k4.c
    public View f(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewInflate = this.f286101q.inflate(this.f286099o, viewGroup, false);
        viewInflate.setTag(new j2(viewInflate));
        ((ImageView) viewInflate.findViewById(R.id.d6o)).setImageResource(this.f5491v);
        return viewInflate;
    }

    public Drawable g(Uri uri) throws PackageManager.NameNotFoundException, NumberFormatException, FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f286093g.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    @Override // k4.c, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i16, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i16, view, viewGroup);
        } catch (RuntimeException e16) {
            View viewInflate = this.f286101q.inflate(this.f286100p, viewGroup, false);
            if (viewInflate != null) {
                ((j2) viewInflate.getTag()).f5476a.setText(e16.toString());
            }
            return viewInflate;
        }
    }

    @Override // k4.c, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i16, view, viewGroup);
        } catch (RuntimeException e16) {
            View viewF = f(this.f286093g, this.f286092f, viewGroup);
            ((j2) viewF.getTag()).f5476a.setText(e16.toString());
            return viewF;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable h(java.lang.String r9) throws android.content.pm.PackageManager.NameNotFoundException, java.lang.NumberFormatException, java.io.IOException {
        /*
            r8 = this;
            java.util.WeakHashMap r0 = r8.f5490u
            android.content.Context r1 = r8.f5489t
            java.lang.String r2 = "android.resource://"
            r3 = 0
            if (r9 == 0) goto Ld6
            boolean r4 = r9.isEmpty()
            if (r4 != 0) goto Ld6
            java.lang.String r4 = "0"
            boolean r4 = r4.equals(r9)
            if (r4 == 0) goto L19
            goto Ld6
        L19:
            int r4 = java.lang.Integer.parseInt(r9)     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            r5.<init>(r2)     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            java.lang.String r2 = r1.getPackageName()     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            r5.append(r2)     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            java.lang.String r2 = "/"
            r5.append(r2)     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            r5.append(r4)     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            java.lang.String r2 = r5.toString()     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            java.lang.Object r5 = r0.get(r2)     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            android.graphics.drawable.Drawable$ConstantState r5 = (android.graphics.drawable.Drawable.ConstantState) r5     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            if (r5 != 0) goto L3f
            r5 = r3
            goto L43
        L3f:
            android.graphics.drawable.Drawable r5 = r5.newDrawable()     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
        L43:
            if (r5 == 0) goto L46
            return r5
        L46:
            java.lang.Object r5 = u3.j.f369215a     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            android.graphics.drawable.Drawable r4 = u3.e.b(r1, r4)     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            if (r4 == 0) goto L55
            android.graphics.drawable.Drawable$ConstantState r5 = r4.getConstantState()     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
            r0.put(r2, r5)     // Catch: android.content.res.Resources.NotFoundException -> L56 java.lang.NumberFormatException -> L57
        L55:
            return r4
        L56:
            return r3
        L57:
            java.lang.Object r2 = r0.get(r9)
            android.graphics.drawable.Drawable$ConstantState r2 = (android.graphics.drawable.Drawable.ConstantState) r2
            if (r2 != 0) goto L61
            r2 = r3
            goto L65
        L61:
            android.graphics.drawable.Drawable r2 = r2.newDrawable()
        L65:
            if (r2 == 0) goto L68
            return r2
        L68:
            android.net.Uri r2 = android.net.Uri.parse(r9)
            java.lang.String r4 = "Failed to open "
            java.lang.String r5 = "Resource does not exist: "
            java.lang.String r6 = r2.getScheme()     // Catch: java.io.FileNotFoundException -> Lc6
            java.lang.String r7 = "android.resource"
            boolean r6 = r7.equals(r6)     // Catch: java.io.FileNotFoundException -> Lc6
            if (r6 == 0) goto L94
            android.graphics.drawable.Drawable r1 = r8.g(r2)     // Catch: android.content.res.Resources.NotFoundException -> L82 java.io.FileNotFoundException -> Lc6
            r3 = r1
            goto Lcd
        L82:
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException     // Catch: java.io.FileNotFoundException -> Lc6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> Lc6
            r4.<init>(r5)     // Catch: java.io.FileNotFoundException -> Lc6
            r4.append(r2)     // Catch: java.io.FileNotFoundException -> Lc6
            java.lang.String r4 = r4.toString()     // Catch: java.io.FileNotFoundException -> Lc6
            r1.<init>(r4)     // Catch: java.io.FileNotFoundException -> Lc6
            throw r1     // Catch: java.io.FileNotFoundException -> Lc6
        L94:
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.io.FileNotFoundException -> Lc6
            java.io.InputStream r1 = r1.openInputStream(r2)     // Catch: java.io.FileNotFoundException -> Lc6
            if (r1 == 0) goto Lb4
            android.graphics.drawable.Drawable r4 = android.graphics.drawable.Drawable.createFromStream(r1, r3)     // Catch: java.lang.Throwable -> Lab
            r1.close()     // Catch: java.io.IOException -> La6
            goto La9
        La6:
            r2.toString()     // Catch: java.io.FileNotFoundException -> Lc6
        La9:
            r3 = r4
            goto Lcd
        Lab:
            r4 = move-exception
            r1.close()     // Catch: java.io.IOException -> Lb0
            goto Lb3
        Lb0:
            r2.toString()     // Catch: java.io.FileNotFoundException -> Lc6
        Lb3:
            throw r4     // Catch: java.io.FileNotFoundException -> Lc6
        Lb4:
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException     // Catch: java.io.FileNotFoundException -> Lc6
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> Lc6
            r5.<init>(r4)     // Catch: java.io.FileNotFoundException -> Lc6
            r5.append(r2)     // Catch: java.io.FileNotFoundException -> Lc6
            java.lang.String r4 = r5.toString()     // Catch: java.io.FileNotFoundException -> Lc6
            r1.<init>(r4)     // Catch: java.io.FileNotFoundException -> Lc6
            throw r1     // Catch: java.io.FileNotFoundException -> Lc6
        Lc6:
            r1 = move-exception
            java.util.Objects.toString(r2)
            r1.getMessage()
        Lcd:
            if (r3 == 0) goto Ld6
            android.graphics.drawable.Drawable$ConstantState r1 = r3.getConstantState()
            r0.put(r9, r1)
        Ld6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.k2.h(java.lang.String):android.graphics.drawable.Drawable");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    public Cursor j(SearchableInfo searchableInfo, String str, int i16) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i16 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i16));
        }
        return this.f286093g.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f286092f;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f286092f;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f5487r.q((CharSequence) tag);
        }
    }
}
