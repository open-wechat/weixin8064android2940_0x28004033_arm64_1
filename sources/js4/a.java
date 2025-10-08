package js4;

import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.tencent.mm.sdk.platformtools.s9;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes11.dex */
public abstract class a extends Resources {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f284011a;

    public a(Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f284011a = resources;
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getAnimation(int i16) {
        return this.f284011a.getAnimation(i16);
    }

    @Override // android.content.res.Resources
    public boolean getBoolean(int i16) {
        return this.f284011a.getBoolean(i16);
    }

    @Override // android.content.res.Resources
    public int getColor(int i16, Resources.Theme theme) {
        return this.f284011a.getColor(i16, theme);
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i16, Resources.Theme theme) {
        return this.f284011a.getColorStateList(i16, theme);
    }

    @Override // android.content.res.Resources
    public Configuration getConfiguration() {
        return this.f284011a.getConfiguration();
    }

    @Override // android.content.res.Resources
    public float getDimension(int i16) {
        return this.f284011a.getDimension(i16);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelOffset(int i16) {
        return this.f284011a.getDimensionPixelOffset(i16);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelSize(int i16) {
        return this.f284011a.getDimensionPixelSize(i16);
    }

    @Override // android.content.res.Resources
    public DisplayMetrics getDisplayMetrics() {
        return this.f284011a.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public float getFraction(int i16, int i17, int i18) {
        return this.f284011a.getFraction(i16, i17, i18);
    }

    @Override // android.content.res.Resources
    public int getIdentifier(String str, String str2, String str3) {
        return this.f284011a.getIdentifier(str, str2, str3);
    }

    @Override // android.content.res.Resources
    public int[] getIntArray(int i16) {
        return this.f284011a.getIntArray(i16);
    }

    @Override // android.content.res.Resources
    public int getInteger(int i16) {
        return this.f284011a.getInteger(i16);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getLayout(int i16) {
        return this.f284011a.getLayout(i16);
    }

    @Override // android.content.res.Resources
    public Movie getMovie(int i16) {
        return this.f284011a.getMovie(i16);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i16, int i17, Object... objArr) {
        return this.f284011a.getQuantityString(i16, i17, objArr);
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int i16, int i17) {
        return s9.e(this.f284011a.getQuantityString(i16, i17));
    }

    @Override // android.content.res.Resources
    public String getResourceEntryName(int i16) {
        return this.f284011a.getResourceEntryName(i16);
    }

    @Override // android.content.res.Resources
    public String getResourceName(int i16) {
        return this.f284011a.getResourceName(i16);
    }

    @Override // android.content.res.Resources
    public String getResourcePackageName(int i16) {
        return this.f284011a.getResourcePackageName(i16);
    }

    @Override // android.content.res.Resources
    public String getResourceTypeName(int i16) {
        return this.f284011a.getResourceTypeName(i16);
    }

    @Override // android.content.res.Resources
    public String getString(int i16) {
        return s9.e(this.f284011a.getString(i16));
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int i16) {
        return this.f284011a.getStringArray(i16);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i16) {
        return s9.e(this.f284011a.getString(i16));
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int i16) {
        return this.f284011a.getTextArray(i16);
    }

    @Override // android.content.res.Resources
    public void getValue(int i16, TypedValue typedValue, boolean z16) throws Resources.NotFoundException {
        this.f284011a.getValue(i16, typedValue, z16);
    }

    @Override // android.content.res.Resources
    public void getValueForDensity(int i16, int i17, TypedValue typedValue, boolean z16) throws Resources.NotFoundException {
        this.f284011a.getValueForDensity(i16, i17, typedValue, z16);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getXml(int i16) {
        return this.f284011a.getXml(i16);
    }

    @Override // android.content.res.Resources
    public TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        return this.f284011a.obtainAttributes(attributeSet, iArr);
    }

    @Override // android.content.res.Resources
    public TypedArray obtainTypedArray(int i16) {
        return this.f284011a.obtainTypedArray(i16);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i16) {
        return this.f284011a.openRawResource(i16);
    }

    @Override // android.content.res.Resources
    public AssetFileDescriptor openRawResourceFd(int i16) {
        return this.f284011a.openRawResourceFd(i16);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) throws XmlPullParserException {
        this.f284011a.parseBundleExtra(str, attributeSet, bundle);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) throws XmlPullParserException, IOException {
        this.f284011a.parseBundleExtras(xmlResourceParser, bundle);
    }

    @Override // android.content.res.Resources
    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        super.updateConfiguration(configuration, displayMetrics);
        Resources resources = this.f284011a;
        if (resources != null) {
            resources.updateConfiguration(configuration, displayMetrics);
        }
    }

    @Override // android.content.res.Resources
    public int getColor(int i16) {
        return this.f284011a.getColor(i16);
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int i16) {
        return this.f284011a.getColorStateList(i16);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i16, int i17) {
        return this.f284011a.getQuantityString(i16, i17);
    }

    @Override // android.content.res.Resources
    public String getString(int i16, Object... objArr) {
        return this.f284011a.getString(i16, objArr);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i16, CharSequence charSequence) {
        return this.f284011a.getText(i16, charSequence);
    }

    @Override // android.content.res.Resources
    public void getValue(String str, TypedValue typedValue, boolean z16) throws Resources.NotFoundException {
        this.f284011a.getValue(str, typedValue, z16);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i16, TypedValue typedValue) {
        return this.f284011a.openRawResource(i16, typedValue);
    }
}
