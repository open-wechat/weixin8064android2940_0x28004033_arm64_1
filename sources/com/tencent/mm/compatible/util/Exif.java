package com.tencent.mm.compatible.util;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import eo.n;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: classes4.dex */
public class Exif {
    public static final int PARSE_EXIF_ERROR_CORRUPT = 1985;
    public static final int PARSE_EXIF_ERROR_NO_EXIF = 1983;
    public static final int PARSE_EXIF_ERROR_NO_JPEG = 1982;
    public static final int PARSE_EXIF_ERROR_UNKNOWN_BYTEALIGN = 1984;
    public static final int PARSE_EXIF_SUCCESS = 0;
    private static final String TAG = "MicroMsg.Exif";
    public double apertureValue;
    public short bitsPerSample;
    public double brightnessValue;
    public String copyright;
    public String dateTime;
    public String dateTimeDigitized;
    public String dateTimeOriginal;
    public double exposureBiasValue;
    public double exposureTime;
    public double fNumber;
    public int fileSource;
    public byte flash;
    public double focalLength;
    public short focalLengthIn35mm;
    public String imageDescription;
    public int imageHeight;
    public int imageWidth;
    public short isoSpeedRatings;
    public String lensModel;
    private ExifInterface mExif;
    public String make;
    public double maxApertureValue;
    public short meteringMode;
    public String model;
    public short orientation;
    public int resolutionX;
    public int resolutionY;
    public int sceneType;
    public double shutterSpeedValue;
    public String software;
    public String subSecTimeOriginal;
    public double subjectDistance;
    public int whiteBalance;
    public String yCbCrSubSampling;
    public double latitude = -1.0d;
    public double longitude = -1.0d;
    public double altitude = 0.0d;

    public static Exif fromFile(String str) {
        Exif exif = new Exif();
        exif.parseFromFile(str);
        return exif;
    }

    public static Exif fromStream(InputStream inputStream) {
        Exif exif = new Exif();
        exif.parseFromStream(inputStream);
        return exif;
    }

    private void readExifFromInterface() {
        ExifInterface exifInterface = this.mExif;
        if (exifInterface == null) {
            return;
        }
        this.imageDescription = exifInterface.getAttribute(ExifInterface.TAG_IMAGE_DESCRIPTION);
        this.make = this.mExif.getAttribute(ExifInterface.TAG_MAKE);
        this.model = this.mExif.getAttribute(ExifInterface.TAG_MODEL);
        this.orientation = (short) this.mExif.getAttributeInt(ExifInterface.TAG_ORIENTATION, 0);
        this.bitsPerSample = (short) this.mExif.getAttributeInt(ExifInterface.TAG_BITS_PER_SAMPLE, 0);
        this.software = this.mExif.getAttribute(ExifInterface.TAG_SOFTWARE);
        this.dateTime = this.mExif.getAttribute(ExifInterface.TAG_DATETIME);
        this.dateTimeOriginal = this.mExif.getAttribute(ExifInterface.TAG_DATETIME_ORIGINAL);
        this.dateTimeDigitized = this.mExif.getAttribute(ExifInterface.TAG_DATETIME_DIGITIZED);
        this.subSecTimeOriginal = this.mExif.getAttribute(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL);
        this.copyright = this.mExif.getAttribute(ExifInterface.TAG_COPYRIGHT);
        this.exposureTime = this.mExif.getAttributeDouble(ExifInterface.TAG_EXPOSURE_TIME, 0.0d);
        this.fNumber = this.mExif.getAttributeDouble(ExifInterface.TAG_F_NUMBER, 0.0d);
        this.isoSpeedRatings = (short) this.mExif.getAttributeInt(ExifInterface.TAG_ISO_SPEED_RATINGS, 0);
        this.brightnessValue = this.mExif.getAttributeDouble(ExifInterface.TAG_BRIGHTNESS_VALUE, 0.0d);
        this.apertureValue = this.mExif.getAttributeDouble(ExifInterface.TAG_APERTURE_VALUE, 0.0d);
        this.maxApertureValue = this.mExif.getAttributeDouble(ExifInterface.TAG_MAX_APERTURE_VALUE, 0.0d);
        this.exposureBiasValue = this.mExif.getAttributeDouble(ExifInterface.TAG_EXPOSURE_BIAS_VALUE, 0.0d);
        this.subjectDistance = this.mExif.getAttributeDouble(ExifInterface.TAG_SUBJECT_DISTANCE, 0.0d);
        this.shutterSpeedValue = this.mExif.getAttributeDouble(ExifInterface.TAG_SHUTTER_SPEED_VALUE, 0.0d);
        this.focalLength = this.mExif.getAttributeDouble(ExifInterface.TAG_FOCAL_LENGTH, 0.0d);
        this.meteringMode = (short) this.mExif.getAttributeInt(ExifInterface.TAG_METERING_MODE, 0);
        this.whiteBalance = this.mExif.getAttributeInt(ExifInterface.TAG_WHITE_BALANCE, 0);
        this.lensModel = this.mExif.getAttribute(ExifInterface.TAG_LENS_MODEL);
        this.isoSpeedRatings = (short) this.mExif.getAttributeInt(ExifInterface.TAG_ISO_SPEED_RATINGS, 0);
        this.flash = (byte) this.mExif.getAttributeInt(ExifInterface.TAG_FLASH, 0);
        this.imageWidth = this.mExif.getAttributeInt(ExifInterface.TAG_IMAGE_WIDTH, 0);
        this.imageHeight = this.mExif.getAttributeInt(ExifInterface.TAG_IMAGE_LENGTH, 0);
        this.resolutionX = this.mExif.getAttributeInt(ExifInterface.TAG_X_RESOLUTION, 72);
        this.resolutionY = this.mExif.getAttributeInt(ExifInterface.TAG_Y_RESOLUTION, 72);
        this.fileSource = this.mExif.getAttributeInt(ExifInterface.TAG_FILE_SOURCE, 0);
        this.sceneType = this.mExif.getAttributeInt(ExifInterface.TAG_SCENE_TYPE, 0);
        double[] latLong = this.mExif.getLatLong();
        if (latLong != null) {
            this.latitude = latLong[0];
            this.longitude = latLong[1];
        }
        this.altitude = this.mExif.getAltitude(0.0d);
    }

    public n getGlobalLocation() {
        double[] latLong;
        ExifInterface exifInterface = this.mExif;
        if (exifInterface == null || (latLong = exifInterface.getLatLong()) == null) {
            return null;
        }
        return new n(latLong[0], latLong[1], this.altitude);
    }

    public n getLocation() {
        double d16 = this.latitude;
        if (d16 < 0.0d) {
            return null;
        }
        double d17 = this.longitude;
        if (d17 < 0.0d) {
            return null;
        }
        return new n(d16, d17, this.altitude);
    }

    public int getOrientationInDegree() {
        ExifInterface exifInterface = this.mExif;
        if (exifInterface != null) {
            return exifInterface.getRotationDegrees();
        }
        short s16 = this.orientation;
        if (s16 == 3) {
            return 180;
        }
        if (s16 != 6) {
            return s16 != 8 ? 0 : 270;
        }
        return 90;
    }

    public long getUxtimeDatatimeOriginal() {
        try {
            if (this.dateTimeOriginal == null) {
                return 0L;
            }
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss").parse(this.dateTimeOriginal).getTime() / 1000;
        } catch (ParseException e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return 0L;
        }
    }

    public boolean isFlipHorizontal() {
        ExifInterface exifInterface = this.mExif;
        if (exifInterface == null) {
            return false;
        }
        int attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
        return attributeInt == 2 || attributeInt == 5;
    }

    public boolean isFlipVertical() {
        ExifInterface exifInterface = this.mExif;
        return exifInterface != null && exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1) == 4;
    }

    public int parseFrom(byte[] bArr) {
        return parseFromStream(new ByteArrayInputStream(bArr));
    }

    public int parseFromFile(String str) {
        InputStream inputStreamF = null;
        try {
            try {
                inputStreamF = w6.F(str);
                this.mExif = new ExifInterface(inputStreamF);
                readExifFromInterface();
                return 0;
            } catch (OutOfMemoryError e16) {
                m2.n(TAG, e16, "parseFromFile", new Object[0]);
                return 0;
            } catch (Throwable th6) {
                m2.s(TAG, "Cannot read EXIF from file '%s': %s", str, th6.getMessage());
                x8.v1(inputStreamF);
                return -1;
            }
        } finally {
            x8.v1(null);
        }
    }

    public int parseFromStream(InputStream inputStream) {
        try {
            this.mExif = new ExifInterface(inputStream);
            readExifFromInterface();
            return 0;
        } catch (Exception e16) {
            m2.s(TAG, "Cannot read EXIF from stream '%s': %s", inputStream, e16.getMessage());
            return -1;
        }
    }

    public int parseFrom(byte[] bArr, int i16, int i17) {
        return parseFromStream(new ByteArrayInputStream(bArr, i16, i17));
    }
}
