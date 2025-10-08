package com.tencent.mm.sdk.platformtools;

import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Deprecated
/* loaded from: classes6.dex */
public class MultiProcessSharedPreferences extends ContentProvider implements SharedPreferences {

    /* renamed from: o, reason: collision with root package name */
    public static String f181923o;

    /* renamed from: p, reason: collision with root package name */
    public static volatile Uri f181924p;

    /* renamed from: d, reason: collision with root package name */
    public final Context f181925d;

    /* renamed from: e, reason: collision with root package name */
    public final String f181926e;

    /* renamed from: f, reason: collision with root package name */
    public final int f181927f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f181928g;

    /* renamed from: h, reason: collision with root package name */
    public List f181929h;

    /* renamed from: i, reason: collision with root package name */
    public BroadcastReceiver f181930i;

    /* renamed from: m, reason: collision with root package name */
    public UriMatcher f181931m;

    /* renamed from: n, reason: collision with root package name */
    public Map f181932n;

    public MultiProcessSharedPreferences() {
    }

    public static SharedPreferences b(Context context, String str, int i16) {
        r4 r4VarH = r4.H(str);
        r4.U(new MultiProcessSharedPreferences(context, str, i16), r4VarH);
        return r4VarH;
    }

    public final void a(Context context) {
        String str;
        PackageInfo packageInfo;
        ProviderInfo[] providerInfoArr;
        if (f181924p == null) {
            Uri uri = f181924p;
            synchronized (this) {
                str = null;
                if (uri == null) {
                    try {
                        packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 8);
                    } catch (PackageManager.NameNotFoundException unused) {
                        packageInfo = null;
                    }
                    if (packageInfo != null && (providerInfoArr = packageInfo.providers) != null) {
                        int length = providerInfoArr.length;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= length) {
                                break;
                            }
                            ProviderInfo providerInfo = providerInfoArr[i16];
                            if (providerInfo.name.equals(MultiProcessSharedPreferences.class.getName())) {
                                str = providerInfo.authority;
                                break;
                            }
                            i16++;
                        }
                    }
                    if (str == null) {
                        str = context.getPackageName() + ".sdk.platformtools.MultiProcessSharedPreferences";
                    }
                    uri = Uri.parse("content://" + str);
                }
                if (str == null) {
                    throw new IllegalArgumentException("'AUTHORITY' initialize failed.");
                }
            }
            f181923o = str;
            f181924p = uri;
        }
    }

    public final Object c(String str, String str2, Object obj) {
        Object obj2 = null;
        if (this.f181928g) {
            return null;
        }
        a(this.f181925d);
        Uri uriWithAppendedPath = Uri.withAppendedPath(Uri.withAppendedPath(f181924p, this.f181926e), str);
        String[] strArr = new String[3];
        strArr[0] = String.valueOf(this.f181927f);
        strArr[1] = str2;
        strArr[2] = obj == null ? null : String.valueOf(obj);
        Cursor cursorQuery = this.f181925d.getContentResolver().query(uriWithAppendedPath, null, null, strArr, null);
        if (cursorQuery != null) {
            try {
                Bundle extras = cursorQuery.getExtras();
                if (extras != null) {
                    obj2 = extras.get("value");
                    extras.clear();
                }
            } catch (Exception unused) {
            }
            cursorQuery.close();
        }
        return obj2 != null ? obj2 : obj;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        Boolean bool = (Boolean) c("contains", str, null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String d(String str) {
        return String.format("%1$s_%2$s", MultiProcessSharedPreferences.class.getName(), str);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external delete");
    }

    public final void e(String str, ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction(d(str));
        intent.setPackage(getContext().getPackageName());
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
        intent.putExtra("value", arrayList);
        getContext().sendBroadcast(intent);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new u4(this);
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        return (Map) c("getAll", null, null);
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z16) {
        Boolean bool = (Boolean) c("getBoolean", str, Boolean.valueOf(z16));
        return bool != null ? bool.booleanValue() : z16;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f16) {
        Float f17 = (Float) c("getFloat", str, Float.valueOf(f16));
        return f17 != null ? f17.floatValue() : f16;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i16) {
        Integer num = (Integer) c("getInt", str, Integer.valueOf(i16));
        return num != null ? num.intValue() : i16;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j16) {
        Long l16 = (Long) c("getLong", str, Long.valueOf(j16));
        return l16 != null ? l16.longValue() : j16;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        String str3 = (String) c("getString", str, str2);
        return str3 != null ? str3 : str2;
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        synchronized (this) {
            Set set2 = (Set) c("getString", str, set);
            if (set2 != null) {
                set = set2;
            }
        }
        return set;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        throw new UnsupportedOperationException("No external call");
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external insert");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        a(getContext());
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.f181931m = uriMatcher;
        uriMatcher.addURI(f181923o, "*/getAll", 1);
        this.f181931m.addURI(f181923o, "*/getString", 2);
        this.f181931m.addURI(f181923o, "*/getInt", 3);
        this.f181931m.addURI(f181923o, "*/getLong", 4);
        this.f181931m.addURI(f181923o, "*/getFloat", 5);
        this.f181931m.addURI(f181923o, "*/getBoolean", 6);
        this.f181931m.addURI(f181923o, "*/contains", 7);
        this.f181931m.addURI(f181923o, "*/apply", 8);
        this.f181931m.addURI(f181923o, "*/commit", 9);
        this.f181931m.addURI(f181923o, "*/registerOnSharedPreferenceChangeListener", 10);
        this.f181931m.addURI(f181923o, "*/unregisterOnSharedPreferenceChangeListener", 11);
        return true;
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks
    public void onLowMemory() {
        Map map = this.f181932n;
        if (map != null) {
            ((HashMap) map).clear();
        }
        super.onLowMemory();
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        Map map = this.f181932n;
        if (map != null) {
            ((HashMap) map).clear();
        }
        super.onTrimMemory(i16);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws NumberFormatException {
        String str3 = uri.getPathSegments().get(0);
        int i16 = Integer.parseInt(strArr2[0]);
        String str4 = strArr2[1];
        String str5 = strArr2[2];
        Bundle bundle = new Bundle();
        switch (this.f181931m.match(uri)) {
            case 1:
                bundle.putSerializable("value", (HashMap) getContext().getSharedPreferences(str3, i16).getAll());
                break;
            case 2:
                bundle.putString("value", getContext().getSharedPreferences(str3, i16).getString(str4, str5));
                break;
            case 3:
                bundle.putInt("value", getContext().getSharedPreferences(str3, i16).getInt(str4, Integer.parseInt(str5)));
                break;
            case 4:
                bundle.putLong("value", getContext().getSharedPreferences(str3, i16).getLong(str4, Long.parseLong(str5)));
                break;
            case 5:
                bundle.putFloat("value", getContext().getSharedPreferences(str3, i16).getFloat(str4, Float.parseFloat(str5)));
                break;
            case 6:
                bundle.putBoolean("value", getContext().getSharedPreferences(str3, i16).getBoolean(str4, Boolean.parseBoolean(str5)));
                break;
            case 7:
                bundle.putBoolean("value", getContext().getSharedPreferences(str3, i16).contains(str4));
                break;
            case 8:
            case 9:
            default:
                throw new IllegalArgumentException("This is Unknown Uri\uff1a" + uri);
            case 10:
                if (this.f181932n == null) {
                    this.f181932n = new HashMap();
                }
                Integer num = (Integer) ((HashMap) this.f181932n).get(str3);
                int iIntValue = (num == null ? 0 : num.intValue()) + 1;
                ((HashMap) this.f181932n).put(str3, Integer.valueOf(iIntValue));
                Integer num2 = (Integer) ((HashMap) this.f181932n).get(str3);
                bundle.putBoolean("value", iIntValue == (num2 == null ? 0 : num2.intValue()));
                break;
            case 11:
                if (this.f181932n == null) {
                    this.f181932n = new HashMap();
                }
                Integer num3 = (Integer) ((HashMap) this.f181932n).get(str3);
                int iIntValue2 = (num3 == null ? 0 : num3.intValue()) - 1;
                if (iIntValue2 > 0) {
                    ((HashMap) this.f181932n).put(str3, Integer.valueOf(iIntValue2));
                    Integer num4 = (Integer) ((HashMap) this.f181932n).get(str3);
                    bundle.putBoolean("value", iIntValue2 == (num4 == null ? 0 : num4.intValue()));
                    break;
                } else {
                    ((HashMap) this.f181932n).remove(str3);
                    bundle.putBoolean("value", !((HashMap) this.f181932n).containsKey(str3));
                    break;
                }
        }
        return new t4(bundle);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        synchronized (this) {
            if (this.f181929h == null) {
                this.f181929h = new ArrayList();
            }
            Boolean bool = (Boolean) c("registerOnSharedPreferenceChangeListener", null, Boolean.FALSE);
            if (bool != null && bool.booleanValue()) {
                this.f181929h.add(new SoftReference(onSharedPreferenceChangeListener));
                if (this.f181930i == null) {
                    this.f181930i = new s4(this);
                    if (eo.h.a(33)) {
                        this.f181925d.registerReceiver(this.f181930i, new IntentFilter(d(this.f181926e)));
                    } else {
                        this.f181925d.registerReceiver(this.f181930i, new IntentFilter(d(this.f181926e)), 4);
                    }
                }
            }
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        BroadcastReceiver broadcastReceiver;
        synchronized (this) {
            c("unregisterOnSharedPreferenceChangeListener", null, Boolean.FALSE);
            if (this.f181929h != null) {
                ArrayList arrayList = new ArrayList();
                for (SoftReference softReference : this.f181929h) {
                    SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = (SharedPreferences.OnSharedPreferenceChangeListener) softReference.get();
                    if (onSharedPreferenceChangeListener2 != null && onSharedPreferenceChangeListener2.equals(onSharedPreferenceChangeListener)) {
                        arrayList.add(softReference);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f181929h.remove((SoftReference) it.next());
                }
                if (this.f181929h.isEmpty() && (broadcastReceiver = this.f181930i) != null) {
                    this.f181925d.unregisterReceiver(broadcastReceiver);
                    this.f181930i = null;
                    this.f181929h = null;
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList;
        int i16 = 0;
        String str2 = uri.getPathSegments().get(0);
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(str2, Integer.parseInt(strArr[0]));
        int iMatch = this.f181931m.match(uri);
        if (iMatch != 8 && iMatch != 9) {
            throw new IllegalArgumentException("This is Unknown Uri\uff1a" + uri);
        }
        Map map = this.f181932n;
        boolean z16 = (map == null || ((HashMap) map).get(str2) == null || ((Integer) ((HashMap) this.f181932n).get(str2)).intValue() <= 0) ? false : true;
        Map<String, ?> map2 = new HashMap<>();
        if (z16) {
            arrayList = new ArrayList();
            map2 = sharedPreferences.getAll();
        } else {
            arrayList = null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (Boolean.parseBoolean(strArr[1])) {
            if (z16 && map2 != null && !map2.isEmpty()) {
                Iterator<Map.Entry<String, ?>> it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getKey());
                }
            }
            editorEdit.clear();
        }
        for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if ((value instanceof u4) || value == null) {
                editorEdit.remove(key);
                if (z16 && map2 != null && map2.containsKey(key)) {
                    arrayList.add(key);
                }
            } else if (z16 && map2 != null && (!map2.containsKey(key) || (map2.containsKey(key) && !value.equals(map2.get(key))))) {
                arrayList.add(key);
            }
            if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Set) {
                try {
                } catch (IllegalAccessException e16) {
                    throw new RuntimeException(e16);
                } catch (IllegalArgumentException e17) {
                    throw new RuntimeException(e17);
                } catch (NoSuchMethodException e18) {
                    throw new RuntimeException(e18);
                } catch (InvocationTargetException e19) {
                    throw new RuntimeException(e19);
                }
            } else if (value instanceof Integer) {
                editorEdit.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                editorEdit.putFloat(key, ((Float) value).floatValue());
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            }
        }
        if (z16 && arrayList.isEmpty()) {
            i16 = 1;
        } else {
            if (iMatch == 8) {
                try {
                    editorEdit.getClass().getDeclaredMethod("apply", new Class[0]).invoke(editorEdit, new Object[0]);
                    e(str2, arrayList);
                } catch (IllegalAccessException e26) {
                    throw new RuntimeException(e26);
                } catch (IllegalArgumentException e27) {
                    throw new RuntimeException(e27);
                } catch (NoSuchMethodException e28) {
                    throw new RuntimeException(e28);
                } catch (InvocationTargetException e29) {
                    throw new RuntimeException(e29);
                }
            } else if (iMatch == 9 && editorEdit.commit()) {
                e(str2, arrayList);
            }
            i16 = 1;
        }
        contentValues.clear();
        return i16;
    }

    public MultiProcessSharedPreferences(Context context, String str, int i16) {
        this.f181925d = context;
        this.f181926e = str;
        this.f181927f = i16;
        this.f181928g = context.getPackageManager().isSafeMode();
    }
}
